
# MenuItem

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **description** | **kotlin.String** |  |  |
| **uuid** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **variants** | [**kotlin.collections.List&lt;MenuPriceVariant&gt;**](MenuPriceVariant.md) | Prices by size or measure. |  |
| **dietary** | [**kotlin.collections.List&lt;DietaryTag&gt;**](DietaryTag.md) | What the item is (vegetarian, gluten-free, …). |  |
| **dietaryOptions** | [**kotlin.collections.List&lt;DietaryTag&gt;**](DietaryTag.md) | What the item can be made on request (\&quot;vegetarian option\&quot;). Never  repeats a tag in &#x60;dietary&#x60;. |  |
| **allergens** | [**kotlin.collections.List&lt;Allergen&gt;**](Allergen.md) | Allergens the item contains: the 14 the EU requires to be declared. |  |
| **labels** | **kotlin.collections.List&lt;kotlin.String&gt;** | Free-form badges (\&quot;Local\&quot;, \&quot;New\&quot;), in the served language. |  |
| **featured** | **kotlin.Boolean** | Highlighted on the menu (a house special). |  |
| **soldOut** | **kotlin.Boolean** | Not available right now. |  |
| **price** | **kotlin.Long** | Price in the currency&#39;s smallest unit (cents for USD). &#x60;null&#x60; for an  item without one (\&quot;market price\&quot;, or priced only by its variants). |  [optional] |
| **imageUrl** | **kotlin.String** | Full public URL of the item&#39;s photo, if it has one. |  [optional] |



