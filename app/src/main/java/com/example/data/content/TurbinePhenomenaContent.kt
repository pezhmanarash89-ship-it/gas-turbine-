package com.example.data.content

import com.example.domain.model.PhenomenonCategoryId
import com.example.domain.model.PhenomenonTopic
import com.example.domain.model.PhenomenonTopicId

object TurbinePhenomenaContent {

    val categories: List<PhenomenonCategoryId> = PhenomenonCategoryId.entries

    val allTopics: List<PhenomenonTopic> = listOf(
        PhenomenaCompressorContent.surge,
        PhenomenaCompressorContent.stall,
        PhenomenaCompressorContent.surgeMargin,
        PhenomenaThermalRotorContent.dewPoint,
        PhenomenaThermalRotorContent.coolingTime,
        PhenomenaThermalRotorContent.cooldown,
        PhenomenaThermalRotorContent.rotorBow
    )

    fun topicsForCategory(categoryId: PhenomenonCategoryId): List<PhenomenonTopic> =
        allTopics.filter { it.id.categoryId == categoryId }.sortedBy { it.id.orderIndex }

    fun byId(topicId: PhenomenonTopicId): PhenomenonTopic =
        allTopics.first { it.id == topicId }

    fun byStorageId(storageId: String): PhenomenonTopic? =
        allTopics.find { it.id.storageId == storageId }
}
