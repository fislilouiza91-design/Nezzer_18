# AliExpress image-search reverse-engineering notes

These notes distinguish the actual image-search upload/search path from unrelated photo-upload implementations found in the same APK.

## Actual local-image search path

- `ImageSearchServiceImpl`, `IrpActivity`, and `IrpPresenter` implement the visual-search flow.
- `IrpPresenter` initializes the local image input and later calls the JS bridge method `ImageSearch.result.setSearchParams` with the uploaded `tfsKey` and search context.
- `Leg1/c.run` reads the selected local image, validates dimensions through `ImageRule`, resizes it, compresses it, and Base64-encodes it without line breaks. The inspected defaults are `maxSize=640`, `minSize=200`; the format selection can be WebP or JPG, with the inspected default configuration selecting JPG.
- `Lbr0/e$a` builds a POST request for `mtop.relationrecommend.aliexpressrecommend.recommend`, version `1.0`, `appId=19587`. The request parameters include `page=1`, `searchBizScene=imageSearch`, `sversion=4.7`, `clientType=android`, `abBucket=supportMuise`, locale/language/app-version/currency/shipping context, `pageSize=10`, `isNewImageSearch=true`, `selectedStyleTab=0`, `isAENSearch`, `supportNJ`, `sourceFrom`, `image_base64`, `image_url`, `image_encoding=base64`, and `image_format`. The local flow selects `uploadType=scanphoto` for album images and `takephoto` for camera images; `sourceFrom` carries `album`, `take`, or `share`.
- The response handler reads `tfsKey` and `url`; `IrpPresenter` forwards `tfsKey` to the image-search JS page under the exact key `tfskey`.
- `ImageSearchV3Presenter` applies the initial `searchParams` map to `ImageSearchDataSourceV3`. After the first result response, it reads `result.pageInfo.fileId` and sets `image` for subsequent paging requests. Therefore the initial results request uses `tfskey`; `image=fileId` is a later-page state value.

## Results request

- `ImageSearchDataSourceV3` adds `searchBizScene=imageSearch`, `style=gallery`, `clientType=android`, `isAENSearch`, `supportNJ`, `appId=19587`, locale/device/shipping context, `pageSize=10`, and page.
- `ImageSearchSimilarV3Activity` consumes `imageSearchSimilarBean` / `imageSearchSimilarObject` and initializes the V3 presenter.
- Product-detail Find Similar is a separate entry: `DetailStoreRcmdManager` creates `subScenario=slide_find_similar` and `isSimilarPage=true` using an already-hosted product image. The SKU out-of-stock helper `t70.c` uses `subScenario=skuOutOfStock` and must not be conflated with gallery image search.

## Other upload implementations (not assumed to be this flow)

- A legacy upload task references `com.taobao.mtop.getUploadFileToken` v2.0 and `com.taobao.mtop.uploadFile` and parses fields such as `resourceUri` and `tfsKey`.
- A separate GDM/FileServer path uses `filebroker.aliexpress.com`, `/a/upload` or `/a/pupload`, and SecurityGuard-derived headers. Static call-site analysis did not establish that it is the local-image search uploader.
- The actual local-image search path found in `Leg1/c` and `Lbr0/e$a` sends `image_base64` through the recommendation API; therefore the unrelated FileServer path is not used as a substitute.

## Nezzer integration status

- Nezzer compresses the selected image to JPEG (max 640 px on the long side, rejects images with a short side under 200 px) and encodes it as Base64 without line breaks.
- It uses the existing Mtop H5 MD5-signing logic to send the `image_base64` request to the AliExpress recommendation endpoint, extracts `tfsKey`/`fileId`, then sends the initial results request with `tfskey=tfsKey` and maps product results into Nezzer's current result UI. `image=fileId` is reserved for subsequent paging requests.
- The native AliExpress request uses `GdmOceanNetScene`; Nezzer does not bundle AliExpress SecurityGuard/GDM libraries. Acceptance of the H5 MD5 signature for the Base64 upload request must be confirmed on a real device. This is the main remaining protocol uncertainty.
- No APK was built. Source-level syntax and JavaScript checks are required before packaging; live server/device behavior remains unverified.
