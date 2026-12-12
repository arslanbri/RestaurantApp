package de.hdmstuttgart.liste.data

import android.content.Context
import android.graphics.Color
import de.hdmstuttgart.liste.DetailActivity.PieChartView
import de.hdmstuttgart.liste.R

class DataManager(private val context: Context) {

    private lateinit var imageList: Array<Int>
    private lateinit var titleList: Array<String>
    private lateinit var descList: Array<String>
    private lateinit var detailImageList: Array<Int>
    private lateinit var descriptionList: Array<String>

    fun initializeData(): ArrayList<DataClass> {
        imageList = arrayOf(
            R.drawable.food_reis_rindfleisch,
            R.drawable.food_spargel_steak,
            R.drawable.food_steak_vegetables,
            R.drawable.food_pasta,
            R.drawable.food_obst,
            R.drawable.food_salat
        )
        titleList = arrayOf(
            "Rindfleisch",
            "Steak-Spargel",
            "Steak-Gemüse",
            "Pasta",
            "Obstteller",
            "Salat",
        )
        descList = arrayOf(
            context.getString(R.string.Rindfleisch),
            context.getString(R.string.SteakSpargel),
            context.getString(R.string.SteakGemüse),
            context.getString(R.string.Pasta),
            context.getString(R.string.Obstteller),
            context.getString(R.string.Salat)
        )
        detailImageList = arrayOf(
            R.drawable.food_reis_rindfleisch,
            R.drawable.food_spargel_steak,
            R.drawable.food_steak_vegetables,
            R.drawable.food_pasta,
            R.drawable.food_obst,
            R.drawable.food_salat
        )
        descriptionList = arrayOf(
            context.getString(R.string.RindfleischDescription),
            context.getString(R.string.SteakSpargelDescription),
            context.getString(R.string.SteakGemüseDescription),
            context.getString(R.string.PastaDescription),
            context.getString(R.string.ObsttellerDescription),
            context.getString(R.string.SalatDescription)
        )

        val dataList = arrayListOf<DataClass>()
        for (i in imageList.indices) {
            val pieChartData = when (titleList[i]) {
                "Rindfleisch" -> listOf(
                    PieChartView.Segment("Kohlenhydrate", 50f, Color.parseColor("#FCA053")),
                    PieChartView.Segment("Protein", 25f, Color.parseColor("#1C536B")),
                    PieChartView.Segment("Fett", 25f, Color.parseColor("#A2E0F0"))
                )
                "Steak-Spargel" -> listOf(
                    PieChartView.Segment("Kohlenhydrate", 10f, Color.parseColor("#FCA053")),
                    PieChartView.Segment("Protein", 50f, Color.parseColor("#1C536B")),
                    PieChartView.Segment("Fett", 40f, Color.parseColor("#A2E0F0"))
                )
                "Steak-Gemüse" -> listOf(
                    PieChartView.Segment("Kohlenhydrate", 15f, Color.parseColor("#FCA053")),
                    PieChartView.Segment("Protein", 45f, Color.parseColor("#1C536B")),
                    PieChartView.Segment("Fett", 40f, Color.parseColor("#A2E0F0"))
                )
                "Pasta" -> listOf(
                    PieChartView.Segment("Kohlenhydrate", 60f, Color.parseColor("#FCA053")),
                    PieChartView.Segment("Protein", 20f, Color.parseColor("#1C536B")),
                    PieChartView.Segment("Fett", 20f, Color.parseColor("#A2E0F0"))
                )
                "Obstteller" -> listOf(
                    PieChartView.Segment("Kohlenhydrate", 90f, Color.parseColor("#FCA053")),
                    PieChartView.Segment("Protein", 5f, Color.parseColor("#1C536B")),
                    PieChartView.Segment("Fett", 5f, Color.parseColor("#A2E0F0"))
                )
                "Salat" -> listOf(
                    PieChartView.Segment("Kohlenhydrate", 50f, Color.parseColor("#FCA053")),
                    PieChartView.Segment("Protein", 10f, Color.parseColor("#1C536B")),
                    PieChartView.Segment("Fett", 40f, Color.parseColor("#A2E0F0"))
                )
                else -> listOf(
                    PieChartView.Segment("Kohlenhydrate", 0f, Color.parseColor("#FCA053")),
                    PieChartView.Segment("Protein", 0f, Color.parseColor("#1C536B")),
                    PieChartView.Segment("Fett", 0f, Color.parseColor("#A2E0F0"))
                )
            }
            val dataClass = DataClass(imageList[i], titleList[i], descList[i], detailImageList[i], descriptionList[i], pieChartData)
            dataList.add(dataClass)
        }
        return dataList
    }
}
