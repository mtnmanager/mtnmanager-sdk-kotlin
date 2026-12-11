
# OverviewTerrainParks

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **total** | **kotlin.Long** | Total number of terrain parks at the resort. |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | When the most recent update to terrain park status or grooming was  made: the latest of the parks&#39; own updates and their &#x60;last_groomed&#x60;. |  |
| **&#x60;open&#x60;** | **kotlin.Long** | Number of terrain parks currently open.  Not included if the terrain parks status feature is disabled. |  [optional] |
| **groomed** | **kotlin.Long** | Number of terrain parks groomed since the resort last closed (see  &#x60;groomed_today&#x60;). Closed terrain parks are not counted.  Not included if the terrain park grooming feature is disabled. |  [optional] |



