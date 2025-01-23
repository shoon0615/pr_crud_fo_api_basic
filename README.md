# SpringBoot-SideProject-CRUD_FrontOffice_API_Basic
스프링 부트 기반의 프론트엔드 API 제공 프로젝트(기본)

## 설명
기본 구조에 충실한 REST API 형식으로 구성되었으며,<br>
별도의 Dto 나 class 없이 연결만 진행하는 BFF(BackForFront) 역할만을 수행합니다.
- Model : `None`
- View : `None`
- Controller : Java

---

### ⚙️ 개발 환경
- **IDE** : IntelliJ(Community - 2023.1)
- **Framework** : SpringBoot(3.x) -> v3.4.1
- **Language** : Java 17 -> Java 19(corretto-19)
- **DB** : `None`
- **ORM** : `None`

### 🖥️ Tip
- **IntelliJ** : <a href="https://github.com/shoon0615/pr_crud_bo_api_basic/blob/master/README/IntelliJ.md">상세보기</a>

### ⭐️ 추가 기능(기본)
- `RestClient` API 호출
- `HttpInterface` API 호출
- `@ConfigurationProperties` yml 정보 호출 -> `Record` 형식
- `final` 인자 고정

### 📂 디렉토리 구조(폴더)
```bash
📦main
 ┣ 📂generated
 ┣ 📂java
 ┃ ┣ 📂com
 ┃ ┃ ┗ 📂side_project
 ┃ ┃ ┃ ┗ 📂pr_crud_fo_api
 ┃ ┃ ┃ ┃ ┣ 📂config
 ┃ ┃ ┃ ┃ ┃ ┣ 📂apiConfig
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂httpInterface
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂autoProxy
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜RestClientConfig.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂properties
 ┃ ┃ ┃ ┃ ┣ 📂enumeration
 ┃ ┃ ┃ ┃ ┣ 📂in
 ┃ ┃ ┃ ┃ ┃ ┣ 📂controller
 ┃ ┃ ┃ ┃ ┃ ┣ 📂service
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂httpInterface
 ┃ ┃ ┃ ┃ ┃ ┗ 📂serviceImpl
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂httpInterface
 ┃ ┃ ┃ ┃ ┣ 📂util
 ┃ ┃ ┃ ┃ ┃ ┗ 📜RestClientUtil.java
 ┃ ┃ ┃ ┃ ┗ 📜PrCrudFoApiApplication.java
 ┃ ┗ 📜lombok.config
 ┗ 📂resources
 ┃ ┣ 📂static
 ┃ ┣ 📂templates
 ┃ ┣ 📜application-url.yml
 ┃ ┗ 📜application.yml
```

### 📜 디렉토리 구조(파일)
```bash
📦main
 ┣ 📂generated
 ┣ 📂java
 ┃ ┣ 📂com
 ┃ ┃ ┗ 📂side_project
 ┃ ┃ ┃ ┗ 📂pr_crud_fo_api
 ┃ ┃ ┃ ┃ ┣ 📂config
 ┃ ┃ ┃ ┃ ┃ ┣ 📂apiConfig
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂httpInterface
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂autoProxy
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜HttpInterfaceAutoProxyAutoConfigure.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜HttpInterfaceFactoryBeanFactoryPostProcessor.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜HttpInterfaceFactoryBeanFactoryPostProcessorRegistrar.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜HttpInterfaceFactory.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜SimpleHttpInterfaceFactory.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜RestClientConfig.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂properties
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜RestClientProperties.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜UrlProperties.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜UrlProperties2.java
 ┃ ┃ ┃ ┃ ┣ 📂enumeration
 ┃ ┃ ┃ ┃ ┣ 📂in
 ┃ ┃ ┃ ┃ ┃ ┣ 📂controller
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜RestCrudController.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂service
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂httpInterface
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜HttpInterfaceService.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudService.java
 ┃ ┃ ┃ ┃ ┃ ┗ 📂serviceImpl
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂httpInterface
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜HttpInterfaceServiceImpl.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudServiceImpl.java
 ┃ ┃ ┃ ┃ ┣ 📂util
 ┃ ┃ ┃ ┃ ┃ ┣ 📜ObjectMapperUtils.java
 ┃ ┃ ┃ ┃ ┃ ┗ 📜RestClientUtil.java
 ┃ ┃ ┃ ┃ ┗ 📜PrCrudFoApiApplication.java
 ┃ ┗ 📜lombok.config
 ┗ 📂resources
 ┃ ┣ 📂static
 ┃ ┣ 📂templates
 ┃ ┣ 📜application-url.yml
 ┃ ┗ 📜application.yml
```
