package com.example.lab4mobile.data.repository

import com.example.lab4mobile.R
import com.example.lab4mobile.data.model.CityCategory
import com.example.lab4mobile.data.model.Recommendation

object CityRepository {
    private val _categories = listOf(
        CityCategory(1, R.string.cat_parks, R.drawable.kirov_park1),
        CityCategory(2, R.string.cat_universities, R.drawable.udgu1),
        CityCategory(3, R.string.cat_shopping_centers, R.drawable.avrora1)
    )

    private val recommendations = listOf(
        Recommendation(
            1,
            1,
            R.string.rec_park_1,
            R.string.desc_park_1,
            R.drawable.kirov_park2,
            R.drawable.kirov_park3
        ),
        Recommendation(
            2,
            1,
            R.string.rec_park_3,
            R.string.desc_park_3,
            R.drawable.gorkogo_park1,
            R.drawable.gorkogo_park2
        ),
        Recommendation(
            3,
            1,
            R.string.rec_park_2,
            R.string.desc_park_2,
            R.drawable.sosnovy_bor_park1,
            R.drawable.sosnovy_bor_park2
        ),
        Recommendation(
            4,
            1,
            R.string.rec_park_4,
            R.string.desc_park_4,
            R.drawable.cosmonauts_park1,
            R.drawable.cosmonauts_park2
        ),
        Recommendation(
            5,
            1,
            R.string.rec_park_5,
            R.string.desc_park_5,
            R.drawable.central_square1,
            R.drawable.central_square2
        ),

        Recommendation(
            6,
            2,
            R.string.rec_university_1,
            R.string.desc_university_1,
            R.drawable.udgu2,
            R.drawable.udgu3
        ),
        Recommendation(
            7,
            2,
            R.string.rec_university_2,
            R.string.desc_university_2,
            R.drawable.istu1,
            R.drawable.istu2
        ),
        Recommendation(
            8,
            2,
            R.string.rec_university_3,
            R.string.desc_university_3,
            R.drawable.igma1,
            R.drawable.igma2
        ),
        Recommendation(
            9,
            2,
            R.string.rec_university_4,
            R.string.desc_university_4,
            R.drawable.agricultural_academy1,
            R.drawable.agricultural_academy2
        ),
        Recommendation(
            10,
            2,
            R.string.rec_university_5,
            R.string.desc_university_5,
            R.drawable.culture_college1,
            R.drawable.culture_college2
        ),

        Recommendation(
            11,
            3,
            R.string.rec_shopping_center_1,
            R.string.desc_shopping_center_1,
            R.drawable.avrora2,
            R.drawable.avrora3
        ),
        Recommendation(
            12,
            3,
            R.string.rec_shopping_center_2,
            R.string.desc_shopping_center_2,
            R.drawable.petrovskiy1,
            R.drawable.petrovskiy2
        ),
        Recommendation(
            13,
            3,
            R.string.rec_shopping_center_3,
            R.string.desc_shopping_center_3,
            R.drawable.italmas1,
            R.drawable.italmas2
        ),
        Recommendation(
            14,
            3,
            R.string.rec_shopping_center_4,
            R.string.desc_shopping_center_4,
            R.drawable.sigma_mall1,
            R.drawable.sigma_mall2
        ),
        Recommendation(
            15,
            3,
            R.string.rec_shopping_center_5,
            R.string.desc_shopping_center_5,
            R.drawable.tsum1,
            R.drawable.tsum2
        )
    )

    fun getCategories(): List<CityCategory> = _categories

    fun getRecommendations(categoryId: Int): List<Recommendation> {
        return recommendations.filter { it.categoryId == categoryId }
    }

    fun getRecommendationById(id: Int): Recommendation? {
        return recommendations.find { it.id == id }
    }
}
