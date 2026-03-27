package com.example.framework.api.model

import com.fasterxml.jackson.annotation.JsonProperty

data class TagsItem(
    @JsonProperty("id")
    val id: Long? = null,

    @JsonProperty("name")
    val name: String? = null
)

data class Category(
    @JsonProperty("id")
    val id: Long? = null,

    @JsonProperty("name")
    val name: String? = null
)

data class PetRoot(
    @JsonProperty("id")
    val id: Long? = null,

    @JsonProperty("category")
    val category: Category? = null,

    @JsonProperty("name")
    val name: String? = null,

    @JsonProperty("photoUrls")
    val photoUrls: List<String>? = null,

    @JsonProperty("tags")
    val tags: List<TagsItem>? = null,

    @JsonProperty("status")
    val status: String? = null
)