package com.example.firstapplication.data.mappers

import com.example.firstapplication.data.models.ProductDto
import com.example.firstapplication.data.models.RatingDto
import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.models.Rating


fun ProductDto.toDomain(): Product{
    return Product(
        id = this.id ?: -1,
        title = this.title ?: "",
        price = this.price ?: 0.0,
        description =  this.description ?: "",
        category = this.category ?: "",
        image = this.image ?:"",
        rating = this.rating?.toDomain() ?: Rating.empty()
    )

}

fun RatingDto.toDomain() : Rating {
    return Rating(
        rate = this.rate ?: 0.0,
        count = this.count ?: 0
    )
}