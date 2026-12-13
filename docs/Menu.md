
# Menu

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **description** | **kotlin.String** |  |  |
| **uuid** | **kotlin.String** |  |  |
| **amenityUuid** | **kotlin.String** | The amenity serving the menu. |  |
| **amenitySlug** | **kotlin.String** |  |  |
| **amenityName** | **kotlin.String** |  |  |
| **kind** | [**MenuKind**](MenuKind.md) | &#x60;structured&#x60; (sections of items) or &#x60;pdf&#x60; (see &#x60;pdf&#x60;). |  |
| **language** | [**Language**](Language.md) | The language the menu is served in: the best match for the request&#39;s  &#x60;Accept-Language&#x60; among the menu&#39;s languages, else the resort&#39;s  default language, else the menu&#39;s primary language. A field not  translated into it is given in the primary language. |  |
| **languages** | [**kotlin.collections.List&lt;Language&gt;**](Language.md) | Every language the menu is written in, primary first. |  |
| **name** | **kotlin.String** |  |  |
| **currency** | **kotlin.String** | ISO 4217 code the prices are in. |  |
| **availability** | [**kotlin.collections.List&lt;MenuAvailability&gt;**](MenuAvailability.md) | When the menu is served, in the resort&#39;s timezone; empty for whenever  the amenity is open. Days are 0-6 where 0 is Sunday; an &#x60;end&#x60; before  its &#x60;start&#x60; runs past midnight. |  |
| **sections** | [**kotlin.collections.List&lt;MenuSection&gt;**](MenuSection.md) | A structured menu&#39;s sections, in order. Empty for a PDF menu. |  |
| **validFrom** | **kotlin.String** | First day of the menu&#39;s season (&#x60;YYYY-MM-DD&#x60;), if it has one. |  [optional] |
| **validUntil** | **kotlin.String** | Last day of the menu&#39;s season (&#x60;YYYY-MM-DD&#x60;), if it has one. |  [optional] |
| **pdf** | [**MenuPdf**](MenuPdf.md) | A PDF menu&#39;s file. &#x60;null&#x60; for a structured menu, or a PDF menu with no  file uploaded yet. |  [optional] |



