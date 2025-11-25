package com.adrienben.tools.gltf

// Standard Java decoder fails for unknown reasons.

private val enctable = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
private val dectable = IntArray(256) { -1 }

fun encode3to4(src: ByteArray, offset: Int): CharArray {
    val a = src.getOrNull(offset)?.toInt()?.and(0xFF) ?: 0
    val b = src.getOrNull(offset + 1)?.toInt()?.and(0xFF) ?: 0
    val c = src.getOrNull(offset + 2)?.toInt()?.and(0xFF) ?: 0
    val dst = CharArray(4)
    dst[0] = enctable[(a and 0xFC) shr 2]
    dst[1] = enctable[((a and 0x03) shl 4) or ((b and 0xF0) shr 4)]
    dst[2] = enctable[((b and 0x0F) shl 2) or ((c and 0xC0) shr 6)]
    dst[3] = enctable[c and 0x3F]
    return dst
}

fun decode4to3(src: CharArray): ByteArray {
    val dec = IntArray(4)
    dec[0] = dectable[src[0].code]
    dec[1] = dectable[src[1].code]
    dec[2] = dectable[src[2].code]
    dec[3] = dectable[src[3].code]

    val out = ByteArray(3)
    out[0] = (((dec[0] shl 2) or ((dec[1] and 0x30) shr 4)) and 0xFF).toByte()
    out[1] = (((dec[1] and 0x0F) shl 4) or ((dec[2] and 0x3C) shr 2) and 0xFF).toByte()
    out[2] = ((((dec[2] and 0x03) shl 6) or (dec[3] and 0x3F)) and 0xFF).toByte()
    return out
}

private val stream = CharArray(4) { '\u0000' }
private var streamPos = 0

fun decodeStreamPut(c: Char): ByteArray? {
    val idx = if (c.code in 0..255) dectable[c.code] else -1
    if (idx >= 0) {
        stream[streamPos++] = c
    }
    if (streamPos == 4) {
        val res = decode4to3(stream)
        for (i in 0 until 4) stream[i] = '\u0000'
        streamPos = 0
        return res
    }
    return null
}

fun decodeBase64(input: String) : ByteArray{
    for (i in dectable.indices) dectable[i] = -1
    for (i in enctable.indices) dectable[enctable[i].code] = i
    val bytes: ByteArray = input.encodeToByteArray()

    var out = ByteArray(0)


    for (b in bytes) {
        val c = (b.toInt() and 0xFF).toChar()
        val res = decodeStreamPut(c)
        if (res != null) {
            out += res
        }
    }

    for (i in 0 until 3) {
        val res = decodeStreamPut('A')
        if (res != null) {
            out += res
        }
    }
    return out
}


private val DATA_URI_REGEX = Regex("data:.*(?:;base64)?,(.*)")

/**
 * String extensions to decode a models URI if it matches the models uri pattern.
 *
 * It returns a [ByteArray] or null if the string does not match the required pattern.
 */
internal fun String.decodeDataUri(): ByteArray? {
    val base64 = DATA_URI_REGEX.find(this)?.groupValues?.get(1) ?: return null

    val sb64 : String = "$base64=="
    val output: ByteArray
    try {
        output = decodeBase64(sb64)
    }
    catch (e: Throwable) {
        return null
    }
    return output
}
