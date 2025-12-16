/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.lunchtray.datasource

import com.example.lunchtray.model.MenuItem.StarterItem
import com.example.lunchtray.model.MenuItem.MainItem
import com.example.lunchtray.model.MenuItem.DessertItem

/**
 * Map of available menu items for Maxi & Sherry Dine and Lounge.
 */
object DataSource {

    val starterMenuItems = listOf(
        StarterItem(
            name = "Onion Rings",
            description = "Slice of onions, coated with butter, bread crumbs, flour and deep fried until golden brown.",
            price = 22500.00
        ),
        StarterItem(
            name = "Salmon Sunrise",
            description = "Smoked salmon on a garlic hot cake with Caribbean Avo Salad topped with soft boiled egg",
            price = 33000.00
        ),
        StarterItem(
            name = "Beef Salad",
            description = "A well-done cooked beef combined with aromatic herbs and crisp salad ingredients dressed with punchy lime dressing and topped with crispy shallots",
            price = 25500.00
        ),
        StarterItem(
            name = "Chicken Wings Peri-Peri",
            description = "Pan fried with onions, coriander and fresh chillies served to your taste, mild or hot",
            price = 27500.00
        ),
        StarterItem(
            name = "Zinziri",
            description = "Open grilled quals with tender carefully selected natural flavours from herbs and spices",
            price = 29500.00
        ),
        StarterItem(
            name = "Bruschetta",
            description = "Diced tomatoes, garlic and melted mozzarella",
            price = 25000.00
        ),
        StarterItem(
            name = "Sweet Chilli Chicken with Sesame Seeds",
            description = "Tender strips of chicken with sweet chilli and sesame seeds",
            price = 25500.00
        ),
        StarterItem(
            name = "Thai Vegetable Spring Rolls",
            description = "Deep fried vegetables to its crispy texture served with Creamy Thai sauce",
            price = 25500.00
        )
    )

    val mainMenuItems = listOf(
        MainItem(
            name = "Meat Feast Platter",
            description = "A rich and flavorful selection of beef stir-fry, boiled beef short ribs, grilled beef sausages, pork khwasu khwasu, juicy pork chops, seared bacon, steamed sweet corn, savory meatballs, crispy beef samosas, golden chips, and fluffy rice. This hearty platter is perfect for meat lovers looking for a satisfying feast.",
            price = 450000.00
        ),
        MainItem(
            name = "Grill Master's Platter",
            description = "A hearty mix of flame-grilled quarter chicken, juicy pork chops, flavorful voloso sausage, tender topside steak, garlic-toasted buns, fresh kachumbali salsa, confit tomatoes, sweet corn, and spicy honey chipotle sauce. Packed with smoky flavors and a touch of spice, this platter is perfect for those who love bold, satisfying bites.",
            price = 255000.00
        ),
        MainItem(
            name = "Ricardian Platter",
            description = "A delicious combination of grilled sausages, fresh salad, slow-cooked beef stew, soft chapati, chicken or pork stir-fry, crispy chicken wings, golden French fries, and sweet fried plantains. This platter offers a perfect balance of hearty, savory, and satisfying flavors, making it an ideal choice for sharing.",
            price = 110000.00
        ),
        MainItem(
            name = "Chicken Tenders Platter",
            description = "A feast of crispy, smoky, and flavorful chicken delights, perfect for sharing. Enjoy a delicious mix of sweet, spicy, and tangy bites, served with our signature Bang Bang Sauce—a creamy blend of mayonnaise, sweet chilli, Sriracha, and wine vinegar for the perfect kick.",
            price = 220000.00
        ),
        MainItem(
            name = "Flame-Grilled Quarter Chicken",
            description = "Choose a half chicken marinated with spices, fresh herbs, rock salt and dipped in barbeque sauce",
            price = 39500.00
        ),
        MainItem(
            name = "Peri-Peri Chicken",
            description = "Half chicken marinaed with garlic lemon sauce and fresh Kambuzi Chilli and Worcestershire Sauce",
            price = 78500.00
        ),
        MainItem(
            name = "Chicken Khwasu-Khwasu",
            description = "Chicken or pork sautéed with, garlic, peppers fresh from the garden and spiced with Mango Archar",
            price = 38000.00
        ),
        MainItem(
            name = "Mexican Full Chicken",
            description = "Succulent whole chicken, slow-roasted to golden perfection and bathed in our rich, aromatic house-made sauce. Garnished with fresh herbs and accompanied by a medley of grilled peppers, sautéed onions, and garden vegetables",
            price = 120000.00
        ),
        MainItem(
            name = "Local Chicken for Akosanu",
            description = "Tapped from the experience of a loving and anticipating mother-in-law carefully preparing a traditional Malawian local chicken for a beloved would-be son-in-law on his first visit to her base in the village. Designed to leave long lasting impression!",
            price = 38500.00
        )
    )

    val dessertMenuItems = listOf(
        DessertItem(
            name = "Fried Ice-Cream",
            description = "Scoop of Ice-cream encased in a crispy, fried coating with cornflakes crumbles creating a delightful contrast of hot and cold temperatures",
            price = 25000.00
        ),
        DessertItem(
            name = "Chocolate Cake",
            description = "Served with whipped cream from Tamie’s Bakezone",
            price = 16500.00
        ),
        DessertItem(
            name = "Sherry’s Ice Cream",
            description = "A blend of different tasty flavours of strawberry, vanilla and banana",
            price = 15000.00
        ),
        DessertItem(
            name = "Classic Vanilla Gateau",
            description = "Home-made tasty fresh cake with cream frosting",
            price = 16500.00
        ),
        DessertItem(
            name = "Milk-Shakes",
            description = "A blend of different juice flavours including strawberry, vanilla and banana",
            price = 15000.00
        ),
        DessertItem(
            name = "Fruit Salad",
            description = "A blend of different fruits in one bowl finished with golden sweetness",
            price = 15000.00
        )
    )
}