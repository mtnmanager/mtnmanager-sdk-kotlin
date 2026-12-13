
# AppEvent

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **title** | **kotlin.String** |  |  |
| **id** | **kotlin.String** | The site&#39;s id for the event: stable, unique among its events. |  |
| **url** | **kotlin.String** | The event&#39;s page on the website. |  |
| **allDay** | **kotlin.Boolean** | Whether it lasts the whole day (or days): show dates, not times. |  |
| **repeats** | **kotlin.Boolean** | Whether it repeats (weekly or monthly); &#x60;dates&#x60; lists the next ones. |  |
| **startsAt** | **kotlin.String** | Its next date: &#x60;dates[0]&#x60;. |  |
| **dates** | [**kotlin.collections.List&lt;AppEventDate&gt;**](AppEventDate.md) | Its upcoming dates, soonest first; one for an event that doesn&#39;t repeat. |  |
| **bodyMarkdown** | **kotlin.String** | The event&#39;s text, as &#x60;AppNewsArticle.body_markdown&#x60;. |  |
| **updatedAt** | **kotlin.String** |  |  [optional] |
| **category** | **kotlin.String** | &#x60;competition&#x60;, &#x60;music&#x60;, &#x60;family&#x60;, &#x60;clinic&#x60;, &#x60;food&#x60;, &#x60;community&#x60;,  &#x60;promotion&#x60; or &#x60;other&#x60;; a newer site may send others. |  [optional] |
| **endsAt** | **kotlin.String** |  |  [optional] |
| **location** | **kotlin.String** |  |  [optional] |
| **summary** | **kotlin.String** |  |  [optional] |
| **image** | [**AppContentImage**](AppContentImage.md) |  |  [optional] |
| **link** | [**AppContentLink**](AppContentLink.md) | The event&#39;s call to action (sign up, tickets…), when it has one. |  [optional] |



