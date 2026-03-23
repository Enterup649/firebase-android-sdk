/*
 * Copyright 2024 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.firebase.ai.type

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Configuration for the "Thinking" feature, which allows the model to process information more
 * deeply before responding.
 *
 * @property includeThoughts Whether to include the model's thoughts in the response.
 */
public class ThinkingConfig(
  public val includeThoughts: Boolean = false,
) {
  internal fun toInternal() = Internal(includeThoughts = includeThoughts)

  @Serializable
  internal data class Internal(
    @SerialName("include_thoughts") val includeThoughts: Boolean,
  )
}
