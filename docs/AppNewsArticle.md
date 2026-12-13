
# AppNewsArticle

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **title** | **kotlin.String** |  |  |
| **id** | **kotlin.String** | The site&#39;s id for the article: stable, unique among its news. |  |
| **url** | **kotlin.String** | The article&#39;s page on the website. |  |
| **publishedAt** | **kotlin.String** |  |  |
| **bodyMarkdown** | **kotlin.String** | The article&#39;s text as Markdown: CommonMark plus GFM &#x60;~~strikethrough~~&#x60;,  with paragraphs, hard line breaks, headings from &#x60;##&#x60;, bold, italic,  strikethrough, inline code, quotes, lists, links, images and rules, and  absolute URLs. It has no raw HTML, its links are &#x60;https&#x60;, &#x60;http&#x60;,  &#x60;mailto&#x60; or &#x60;tel&#x60; and its images &#x60;https&#x60; or &#x60;http&#x60;: what the site sends  otherwise is removed here. |  |
| **updatedAt** | **kotlin.String** |  |  [optional] |
| **author** | **kotlin.String** |  |  [optional] |
| **excerpt** | **kotlin.String** |  |  [optional] |
| **image** | [**AppContentImage**](AppContentImage.md) |  |  [optional] |



