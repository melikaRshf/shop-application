package info.melikarashidifard.shopapplication.model


data class ProductModel(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val price:  String = "",
    val actualprice:  String = "",
    val category:  String = "",
    val image:  List<Int> = emptyList(),
)
