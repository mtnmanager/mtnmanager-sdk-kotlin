@file:OptIn(ExperimentalSerializationApi::class)

package com.mtnmanager.sdk.infrastructure

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.nullable
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/**
 * A value that can be encoded as a value ([EncodeValue]), as an explicit `null` ([EncodeNull]),
 * or left out of the payload entirely ([EncodeNothing]). Intended for request payloads such as
 * PATCH bodies, where a missing field means "leave it" and `null` means "clear it".
 *
 * Generated for properties marked with the `x-null-encodable` vendor extension. Such properties
 * default to [EncodeNothing] and are annotated `@EncodeDefault(EncodeDefault.Mode.NEVER)`, so they
 * are omitted from the JSON while unset.
 */
@Serializable(with = NullEncodableSerializer::class)
sealed interface NullEncodable<out T> {
    /** Leave the field out of the payload. */
    data object EncodeNothing : NullEncodable<Nothing>

    /** Encode the field as an explicit `null`. */
    data object EncodeNull : NullEncodable<Nothing>

    /** Encode the field with the given [value]. */
    data class EncodeValue<T>(val value: T) : NullEncodable<T>
}

/**
 * Serializer for [NullEncodable]. Decodes `null` as [NullEncodable.EncodeNull] and any other value as
 * [NullEncodable.EncodeValue]; a missing key keeps the property default, [NullEncodable.EncodeNothing].
 */
class NullEncodableSerializer<T>(private val valueSerializer: KSerializer<T>) : KSerializer<NullEncodable<T>> {
    override val descriptor: SerialDescriptor = valueSerializer.descriptor.nullable

    override fun deserialize(decoder: Decoder): NullEncodable<T> =
        if (decoder.decodeNotNullMark()) {
            NullEncodable.EncodeValue(decoder.decodeSerializableValue(valueSerializer))
        } else {
            decoder.decodeNull()
            NullEncodable.EncodeNull
        }

    override fun serialize(encoder: Encoder, value: NullEncodable<T>) {
        when (value) {
            NullEncodable.EncodeNothing -> throw SerializationException(
                "NullEncodable.EncodeNothing cannot be serialized. Annotate the property with " +
                    "@EncodeDefault(EncodeDefault.Mode.NEVER) and default it to NullEncodable.EncodeNothing so it is omitted."
            )
            NullEncodable.EncodeNull -> encoder.encodeNull()
            is NullEncodable.EncodeValue -> encoder.encodeSerializableValue(valueSerializer, value.value)
        }
    }
}
