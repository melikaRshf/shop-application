package info.melikarashidifard.shopapplication.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import info.melikarashidifard.shopapplication.R
import info.melikarashidifard.shopapplication.components.ProductItemView
import info.melikarashidifard.shopapplication.model.CategoryModel
import info.melikarashidifard.shopapplication.model.ProductModel
import info.melikarashidifard.shopapplication.viewmodel.ProductViewModel
import kotlin.collections.chunked



@Composable
fun CategoryProductaPage(modifier: Modifier = Modifier, categoryId: String
){


    val products = getFakeProductsForCategory(categoryId)

    LazyColumn(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp)
    ) {

        val chunkedProducts: List<List<ProductModel>> = products.chunked(2)

        items(chunkedProducts) { productChunk ->
            Row  {
                productChunk.forEach{ product ->
                    ProductItemView(modifier = modifier.weight(1f), product = product)
                }
                if(productChunk.size==1){
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
fun getFakeProductsForCategory(categoryId: String): List<ProductModel> {
    return when (categoryId) {

        "لباس" -> listOf(
            ProductModel(
                id = "1",
                title = "تی‌شرت مردانه",
                description = "تیشرت اورسایز TS1963Gr با ترکیبی از 90% نخ و 10% پلی استر تولید شده است. نخ طبیعی پنبه باعث ایجاد حس راحتی و جذابیت در این تیشرت می\u200Cشود و پلی استر به دلیل خواصی همچون مقاومت بیشتر در برابر کشش، پایداری شکل و عدم پرزدهی، مانع از خرابی و پوسیدگی شده است. تیشرت اورسایز دارای طراحی ساده و مدرن با یقه گرد و بدون دکمه می\u200Cباشد که به راحتی با هر نوع شلوار یا شلوارک ورزشی قابل ترکیب می\u200Cباشد. این تیشرت دارای چاپ رفلکس یا همان شبرنگ در پایین سمت چپ راست جلوی تیشرت است همچنین این تیشرت با در نظر گرفتن اصول آسان پوشی، برای استفاده روزمره و ورزش\u200Cهای مختلف بسیار مناسب است.",
                price = "200000",
                actualprice = "15000",
                category = "لباس",
                image = listOf(R.drawable.tshirt1, R.drawable.tshirt2)
            ),
            ProductModel( id = "2",
                title = "ژاکت مردانه",
                description = "در هوای دلنشین سرد پاییزی و زمستانی ژاکت در دسته پوشاکی قرار می\u200Cگیرد که زیبایی خاصی به استایل شما می دهد. از ویژگی های منحصر به فرد این محصول تمام پنبه قابلیت ست کردن آن با پیراهن و انواع شلوار مردانه می باشد. این لباس در دسته پوشاکی قرار دارد که وجود آن در کمد همه\u200Cی افراد ضروری است. ژاکت مردانه مالدینی یکی از این البسه ای است که می\u200Cتواند انتظارات شما را برای ساخت استایلی متفاوت برآورده کند. این ژاکت از جنس الیاف نخی است که امروزه در صنعت تولید پوشاک یکی از بهترین الیاف\u200Cهای طبیعی محسوب می\u200Cشود. این الیاف بسیار سبک بوده، بافتی نرم دارد و گردش هوا در آن به خوبی انجام می\u200Cشود در نتیجه از تعریق زیاد بدن جلوگیری می\u200Cکند. فرم این لباس معمولی بوده و قد آن تا روی باسن است. قد آستین این ژاکت مردانه بلند بوده و یقه آن هفت است. اگر به دنبال خرید یک ژاکت جذاب برای استفاده روزمره هستید این کالا گزینه مناسبی برای خرید است",
                price = "200000",
                actualprice = "15000",
                category = "لباس",
                image = listOf(R.drawable.jacket1, R.drawable.jacket2)),
            ProductModel(
                id = "3",
                title = "تی‌شرت مردانه",
                description = "تی‌شرت نخی با کیفیت عالی",
                price = "200000",
                actualprice = "15000",
                category = "لباس",
                image = listOf(R.drawable.tshirt1, R.drawable.tshirt2)
            ),
            ProductModel( id = "4",
                title = "ژاکت مردانه",
                description = "در هوای دلنشین سرد پاییزی و زمستانی ژاکت در دسته پوشاکی قرار می\u200Cگیرد که زیبایی خاصی به استایل شما می دهد. از ویژگی های منحصر به فرد این محصول تمام پنبه قابلیت ست کردن آن با پیراهن و انواع شلوار مردانه می باشد. این لباس در دسته پوشاکی قرار دارد که وجود آن در کمد همه\u200Cی افراد ضروری است. ژاکت مردانه مالدینی یکی از این البسه ای است که می\u200Cتواند انتظارات شما را برای ساخت استایلی متفاوت برآورده کند. این ژاکت از جنس الیاف نخی است که امروزه در صنعت تولید پوشاک یکی از بهترین الیاف\u200Cهای طبیعی محسوب می\u200Cشود. این الیاف بسیار سبک بوده، بافتی نرم دارد و گردش هوا در آن به خوبی انجام می\u200Cشود در نتیجه از تعریق زیاد بدن جلوگیری می\u200Cکند. فرم این لباس معمولی بوده و قد آن تا روی باسن است. قد آستین این ژاکت مردانه بلند بوده و یقه آن هفت است. اگر به دنبال خرید یک ژاکت جذاب برای استفاده روزمره هستید این کالا گزینه مناسبی برای خرید است",
                price = "200000",
                actualprice = "15000",
                category = "لباس",
                image = listOf(R.drawable.jacket1, R.drawable.jacket2)),


            )
        "آشپزخانه" -> listOf(
            ProductModel(
                id = "5",
                title = "قابلمه تفلون",
                description = "قابلمه پارس استیل مدل 200 سایز 20 با بدنه\u200Cای از استیل ضدزنگ و ضدخش برای پختن غذایی سالم و لذت\u200Cبخش بهترین گزینه است. ظروف استیل از قدیم ایام بسیار مورد استقابل و توجه بوده\u200Cاند. دلیل اهمیت این ظروف دوام طولانی مدت و سازگاری با انواع مواد غذایی است. برای شستن ظروف استیل هیچ نگرانی به خود راه ندهید. فقط کافیست برای مدت کوتاهی مقداری آب گرم در آن ریخته تا کاملا تمیز شود. حتی استفاده از ماشین ظرف\u200Cشویی برای شستن قابلمه پارس \u200Cاستیل بلامانع است. قابلمه پارس استیل دارای گنجایش 3.3 لیتر بوده و با ارتفاع 10 سانتی\u200Cمتر برای دو تا چهار نفر کافی خواهد بود. کفی آلومینیوم سه\u200Cلایه مانع از چسبندگی و سوختن غذا می\u200Cشود و حرارت به\u200Cصورت یکنواخت به تمام ظرف منتقل می\u200C\u200Cشود. محصولات پارس استیل با انواع اجاق\u200Cگازها سازگار است و هیچ آسیبی به کف ظرف و گاز وارد نخواهد آمد.",
                price = "450000",
                actualprice = "400000",
                category = "آشپزخانه",
                image = listOf(R.drawable.pan1, R.drawable.pan2,R.drawable.pan3)
            ),
            ProductModel( id = "6",
                title = "چاقوی آشپزخانه",
                description = "این چاقو بعنوان تیزترین چاقوی اره ای جهان شناخته میشود که توسط GIFFINI ایتالیا ارایه شده و بسیار کابردی میباشد و بعنوان یک چاقوی همه کاره در آشپزخانه به شما کمک خواهد کرد که از کارکردن با این چاقو و آشپزی لذت ببرید.",
                price = "90000",
                actualprice = "80000",
                category = "آشپزخانه",
                image = listOf(R.drawable.knife1, R.drawable.knife2)),
        )

        "الکترونیکی" -> listOf(
            ProductModel(
                id = "7",
                title = "گوشی موبایل",
                description = "آیفون 16 پرو مکس، جدیدترین شاهکار اپل، با طراحی شیک، دوربین\u200Cهای بی\u200Cنظیر و عملکردی فوق\u200Cالعاده، استانداردهای جدیدی را برای گوشی\u200Cهای هوشمند تعریف می\u200Cکند. نمایشگر 6.9 اینچی Super Retina XDR OLED با وضوح بالا و نرخ نوسازی 120 هرتز، تجربه بصری کم\u200Cنظیری را ارائه می\u200Cدهد و بدنه\u200C مقاوم از جنس شیشه و تیتانیوم، زیبایی و دوام را در کنار هم به ارمغان می\u200Cآورد. چیپست قدرتمند A18 Bionic با فناوری 3 نانومتری، به کاربران امکان می\u200Cدهد تا بازی\u200Cها و اپلیکیشن\u200Cهای سنگین را به راحتی اجرا کنند. دوربین\u200Cهای 48، 12 و 48 مگاپیکسلی این گوشی، به ویژه دوربین تله\u200Cفوتو با زوم 5 برابری اپتیکال، تصاویری خیره\u200Cکننده و ویدیوهایی با کیفیت سینمایی ثبت می\u200Cکنند.",
                price = "13000000",
                actualprice = "12000000",
                category = "الکترونیکی",
                image = listOf(R.drawable.iphon16_1, R.drawable.iphon16_2)
            ),
            ProductModel( id = "8",
                title = "لب تاپ",
                description = "مک\u200Cبوک ایر مدل 2025 با نمایشگر ۱۳.۶ اینچی، یکی از جدیدترین لپ\u200Cتاپ\u200Cهای شرکت اپل است که با طراحی بسیار باریک، سبک و مدرن عرضه شده است. این مدل به چیپ قدرتمند Apple M4 مجهز شده که عملکردی سریع و مصرف انرژی بهینه\u200Cتری نسبت به نسل\u200Cهای قبلی ارائه می\u200Cدهد. نمایشگر Liquid Retina با وضوح بالا، رنگ\u200Cهایی زنده و دقیق را ارائه می\u200Cدهد که آن را برای تماشای فیلم، طراحی گرافیکی، و کارهای روزمره ایده\u200Cآل می\u200Cسازد. این مک\u200Cبوک با وزن حدود ۱.۲۴ کیلوگرم، یکی از سبک\u200Cترین لپ\u200Cتاپ\u200Cهای بازار است و به راحتی قابل حمل است. باتری آن نیز بسیار قدرتمند عمل می\u200Cکند و تا ۱۸ ساعت شارژدهی دارد که برای استفاده در طول روز کاملاً مناسب است.",
                price = "10000000",
                actualprice = "11000000",
                category = "الکترونیکی",
                image = listOf(R.drawable.mac1, R.drawable.mac2,R.drawable.mac3)),
        )

        "میوه و سبزیجات" -> listOf(
            ProductModel(
                id = "9",
                title = "سیب قرمز",
                description = "با کیفیت و تازه",
                price = "13000",
                actualprice = "10000",
                category = "میوه و سبزیجات",
                image = listOf(R.drawable.apple)
            ),
            ProductModel( id = "10",
                title = "خیار تازه",
                description = "با کیفیت و تازه",
                price = "8000",
                actualprice = "5000",
                category = "میوه و سبزیجات",
                image = listOf(R.drawable.cucumber)),
        )

        "ورزشی" -> listOf(
            ProductModel(
                id = "11",
                title = "توپ والیبال",
                description = "توپ والیبال میکاسا طرح V200W توپی است حرفه ای و این توپ مخصوص بازی روی چمن است جنس این توپ از فوم است و توپی سبک است که به راحتی می شود یک بازی عالی با این توپ انجام داد.",
                price = "320000",
                actualprice = "300000",
                category = "ورزشی",
                image = listOf(R.drawable.ball1, R.drawable.ball2)
            ),
            ProductModel( id = "12",
                title = "کفش ورزشی",
                description = "با کیفیت عالی",
                price = "1100000",
                actualprice = "1000000",
                category = "ورزشی",
                image = listOf(R.drawable.nike1, R.drawable.nike2)),
        )

        else -> emptyList()
    }
}
