package com.adrienben.tools.gltf.models

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

//internal typealias Extensions = Map<String, Any>
//internal typealias Extras = Any
internal typealias Extensions = Map<String, String>
internal typealias Extras = String
internal typealias FNum = Float


@Serializable
class BufferRaw(
        val uri: String? = null,
        val byteLength: Int,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class BufferViewRaw(
        val buffer: Int,
        val byteOffset: Int? = null,
        val byteLength: Int,
        val byteStride: Int? = null,
        val target: Int? = null,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class IndicesRaw(
    @Contextual
        val bufferView: Int,
        val byteOffset: Int? = null,
        val componentType: Int,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class ValuesRaw(
    @Contextual
        val bufferView: Int,
        val byteOffset: Int? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class SparseRaw(
        val count: Int,
        val indices: IndicesRaw,
        val values: ValuesRaw,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class AccessorRaw(
    val bufferView: Int? = null,
    val byteOffset: Int? = null,
    val componentType: Int,
    val normalized: Boolean? = null,
    val count: Int,
    val type: String,
    val max: List<Double>? = null,
    val min: List<Double>? = null,
    val sparse: SparseRaw? = null,
    val name: String? = null,
    val extensions: Extensions? = null,
    val extras: Extras? = null
)

@Serializable
class SamplerRaw(
        val magFilter: Int? = null,
        val minFilter: Int? = null,
        val wrapS: Int? = null,
        val wrapT: Int? = null,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class ImageRaw(
        val uri: String? = null,
        val mimeType: String? = null,
        val bufferView: Int? = null,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class TextureRaw(
        val sampler: Int? = null,
        val source: Int? = null,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class TextureInfoRaw(
        val index: Int,
        val texCoord: Int? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class NormalTextureInfoRaw(
        val index: Int,
        val texCoord: Int? = null,
        val scale: FNum? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class OcclusionTextureInfoRaw(
        val index: Int,
        val texCoord: Int? = null,
        val strength: FNum? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class PbrMetallicRoughnessRaw(
        val baseColorFactor: List<FNum>? = null,
        val baseColorTexture: TextureInfoRaw? = null,
        val metallicFactor: FNum? = null,
        val roughnessFactor: FNum? = null,
        val metallicRoughnessTexture: TextureInfoRaw? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class MaterialRaw(
        val name: String? = null,
        val pbrMetallicRoughness: PbrMetallicRoughnessRaw? = null,
        val normalTexture: NormalTextureInfoRaw? = null,
        val occlusionTexture: OcclusionTextureInfoRaw? = null,
        val emissiveTexture: TextureInfoRaw? = null,
        val emissiveFactor: List<FNum>? = null,
        val alphaMode: String? = null,
        val alphaCutoff: FNum? = null,
        val doubleSided: Boolean? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class PrimitiveRaw(
        val attributes: Map<String, Int>,
        val indices: Int? = null,
        val material: Int? = null,
        val mode: Int? = null,
        val targets: List<Map<String, Int>>? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class MeshRaw(
        val primitives: List<PrimitiveRaw>,
        val weights: List<FNum>? = null,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class OrthographicRaw(
        val xmag: FNum,
        val ymag: FNum,
        val zfar: FNum,
        val znear: FNum,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class PerspectiveRaw(
        val aspectRatio: FNum? = null,
        val yfov: FNum,
        val zfar: FNum? = null,
        val znear: FNum,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class CameraRaw(
        val orthographic: OrthographicRaw? = null,
        val perspective: PerspectiveRaw? = null,
        val type: String,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class NodeRaw(
        val camera: Int? = null,
        val children: List<Int>? = null,
        val skin: Int? = null,
        val matrix: List<FNum>? = null,
        val mesh: Int? = null,
        val rotation: List<FNum>? = null,
        val scale: List<FNum>? = null,
        val translation: List<FNum>? = null,
        val weights: List<FNum>? = null,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class SkinRaw(
        val inverseBindMatrices: Int? = null,
        val skeleton: Int? = null,
        val joints: List<Int>,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class AnimationTargetRaw(
        val node: Int? = null,
        val path: String,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class AnimationSamplerRaw(
        val input: Int,
        val interpolation: String?,
        val output: Int,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class ChannelRaw(
        val sampler: Int,
        val target: AnimationTargetRaw,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class AnimationRaw(
        val channels: List<ChannelRaw>,
        val samplers: List<AnimationSamplerRaw>,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class SceneRaw(
        val nodes: List<Int>? = null,
        val name: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)

@Serializable
class AssetRaw(
        val copyright: String? = null,
        val generator: String? = null,
        val version: String,
        val minVersion: String? = null,
        val extensions: Extensions? = null,
        val extras: Extras? = null
)
@Serializable
data class GltfAssetRaw(
    val asset: AssetRaw,
    val extensionsUsed: List<String>? = null,
    val extensionsRequired: List<String>? = null,
    val buffers: List<BufferRaw>? = null,
    val bufferViews: List<BufferViewRaw>? = null,
    val accessors: List<AccessorRaw>? = null,
    val samplers: List<SamplerRaw>? = null,
    val images: List<ImageRaw>? = null,
    val textures: List<TextureRaw>? = null,
    val materials: List<MaterialRaw>? = null,
    val meshes: List<MeshRaw>? = null,
    val cameras: List<CameraRaw>? = null,
    val nodes: List<NodeRaw>? = null,
    val skins: List<SkinRaw>? = null,
    val animations: List<AnimationRaw>? = null,
    val scenes: List<SceneRaw>? = null,
    val scene: Int? = null,
    val extensions: Extensions? = null,
    val extras: Extras? = null
)

class GltfRaw(val gltfAssetRaw: GltfAssetRaw, val data: List<ByteArray>)
