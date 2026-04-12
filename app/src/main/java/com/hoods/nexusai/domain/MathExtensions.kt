package com.hoods.nexusai.domain

import kotlin.math.sqrt

fun List<Float>.cosineSimilarity(other: List<Float>): Float {
    if (this.size != other.size) return 0f
    var dotProduct = 0f
    var normA = 0f
    var normB = 0f
    for (i in this.indices){
        dotProduct += this[i] * other[i]
        normA += this[i] * this[i]
        normB += other[i] * other[i]
    }
    return if(normA == 0f || normB == 0f) 0f else dotProduct /
            (sqrt(normA.toDouble()) * sqrt(normB.toDouble())).toFloat()

}
