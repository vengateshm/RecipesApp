package dev.vengateshm.recipesapp

import kotlinx.serialization.Serializable

@Serializable
data class Recipe(
    val id: String,
    val title: String,
    val imageUrl: String,
    val ingredients: List<String>,
    val instructions: List<String>
)

val mockRecipes = listOf(
    Recipe(
        id = "1",
        title = "Chocolate Lava Cake",
        imageUrl = "https://images.unsplash.com/photo-1563805042-7684c019e1cb",
        ingredients = listOf(
            "1/2 cup unsalted butter",
            "4 ounces bittersweet chocolate",
            "2 large eggs",
            "2 large egg yolks",
            "1/4 cup sugar",
            "2 teaspoons flour",
            "Pinch of salt"
        ),
        instructions = listOf(
            "Preheat oven to 450°F (230°C).",
            "Grease and flour four 6-ounce ramekins.",
            "Melt butter and chocolate together in a microwave-safe bowl.",
            "In a separate bowl, beat eggs, egg yolks, sugar, and salt until thick and pale.",
            "Fold the chocolate mixture and flour into the egg mixture.",
            "Divide batter among ramekins and bake for 12-14 minutes.",
            "Let stand for 1 minute, then invert onto plates."
        )
    ),
    Recipe(
        id = "2",
        title = "Strawberry Cheesecake",
        imageUrl = "https://images.unsplash.com/photo-1533134242443-d4fd215305ad",
        ingredients = listOf(
            "2 cups graham cracker crumbs",
            "1/2 cup melted butter",
            "24 ounces cream cheese, softened",
            "1 cup sugar",
            "1 teaspoon vanilla extract",
            "3 large eggs",
            "1 cup strawberry swirl or fresh strawberries"
        ),
        instructions = listOf(
            "Preheat oven to 325°F (160°C).",
            "Mix crumbs and butter; press into a springform pan.",
            "Beat cream cheese, sugar, and vanilla until smooth.",
            "Add eggs one at a time, beating on low speed until just combined.",
            "Pour over crust. Top with strawberry swirl.",
            "Bake for 55-60 minutes or until center is almost set.",
            "Cool before refrigerating for at least 4 hours."
        )
    ),
    Recipe(
        id = "3",
        title = "Classic Tiramisu",
        imageUrl = "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9",
        ingredients = listOf(
            "6 egg yolks",
            "3/4 cup sugar",
            "2/3 cup milk",
            "1 1/4 cups heavy cream",
            "1/2 teaspoon vanilla extract",
            "1 pound mascarpone cheese",
            "1/4 cup strong brewed coffee",
            "2 tablespoons rum (optional)",
            "6 ounces ladyfingers",
            "1 tablespoon unsweetened cocoa powder"
        ),
        instructions = listOf(
            "Whisk yolks and sugar; stir in milk and cook over medium heat until boiling.",
            "Beat cream and vanilla until stiff peaks form.",
            "Whisk mascarpone into yolk mixture; fold in whipped cream.",
            "Combine coffee and rum. Dip ladyfingers briefly and layer in a dish.",
            "Spread half of the cream mixture over ladyfingers. Repeat layers.",
            "Refrigerate for at least 4 hours. Dust with cocoa powder before serving."
        )
    ),
    Recipe(
        id = "4",
        title = "Lemon Tart",
        imageUrl = "https://images.unsplash.com/photo-1519915028121-7d3463d20b13",
        ingredients = listOf(
            "1 1/2 cups flour",
            "1/2 cup powdered sugar",
            "3/4 cup cold butter, cubed",
            "4 large eggs",
            "1 1/2 cups granulated sugar",
            "3/4 cup lemon juice",
            "1 tablespoon lemon zest"
        ),
        instructions = listOf(
            "Preheat oven to 350°F (175°C).",
            "Blend flour, powdered sugar, and butter; press into a tart pan.",
            "Bake crust for 20 minutes.",
            "Whisk eggs, granulated sugar, lemon juice, and zest.",
            "Pour over warm crust and bake for another 20 minutes.",
            "Cool completely and dust with powdered sugar."
        )
    )
)
