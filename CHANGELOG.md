# rimfrost-framework-oul-adapter changelog

Changelog of rimfrost-framework-oul-adapter.

## 1.3.0 (2026-12-29)

### Features

-  lägg till dep-check workflow för interna beroenden ([7875a](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/7875aca0a68744d) Ulf Slunga)  

## 1.2.5 (2026-12-20)

### Bug Fixes

-  åtgärda review-kommentarer (FKPOC-1603) ([1936a](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/1936ab177db3a1e) LisaWedin_Ductus)  
-  bump oul-management-api till 2.0.0 och oul-management-regler-api till 0.2.0 (typId i Idtyp) (FKPOC-1603) ([e6c99](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/e6c997fcd7a5ece) LisaWedin_Ductus)  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.40.2 ([76d9e](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/76d9ebdc40ef43a) renovate[bot])  

### Dependency updates

- update dependency org.wiremock:wiremock to v3.13.3 ([65a3b](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/65a3bb429957f91) renovate[bot])  
- update forsakringskassan/.github digest to 28e041c ([5f93c](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/5f93cef2bf8fd30) renovate[bot])  
- update forsakringskassan/.github digest to 1c8b290 ([27a9f](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/27a9f2a30cafcb5) renovate[bot])  
### Other changes

**Update pom.xml**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[ea7a2](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/ea7a271a21f0c67) LisaWedin-Ductus *2026-12-10 14:22:20*


## 1.2.4 (2026-11-24)

### Bug Fixes

-  Fix a spelling error in method name ([54ce6](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/54ce6261c74a2b7) Lars Persson)  
-  Add support for fetching uppgift utforare ([48667](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/48667ac08eab875) Lars Persson)  

## rimfrost-1_3 (2026-11-18)

## 1.2.3 (2026-11-18)

### Bug Fixes

-  bump rimfrost-service-oul-management-api-jaxrs-spec to 1.4.2 ([ebf3f](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/ebf3f4b3cdfb4ef) Ulf Slunga)  

## 1.2.2 (2026-11-12)

### Bug Fixes

-  Add support for ignoring unknown json properties ([abbdd](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/abbdd09203d6c00) Lars Persson)  

### Dependency updates

- update forsakringskassan/.github digest to cbc0db8 ([73571](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/73571d4a6b4a20e) renovate[bot])  
## 1.2.1 (2026-11-05)

### Bug Fixes

-  Remove replyTopic that has been removed from openapi ([a681a](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/a681a5ef22d2284) Lars Persson)  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.40.1.1 ([5e9e0](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/5e9e053374d10db) renovate[bot])  

## 1.2.0 (2026-10-28)

### Features

-  send optional aktivitetId and processvyUrl in process_info when creating uppgift (FKPOC-1159) ([a13d4](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/a13d469bf33b456) LisaWedin_Ductus)  

### Bug Fixes

-  Add assignable flag to CreateOperativeUppgiftRequest ([1270b](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/1270b88ce9e2968) Lars Persson)  
-  Replace github workflows ([75eae](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/75eae553f2169ef) Lars Persson)  
-  Bump rimfrost-service-oul-management-regler-api-jaxrs-spec version ([e9816](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/e9816f86d3c0e2a) Lars Persson)  
-  **deps**  update dependency org.immutables:bom to v2.12.3 ([b8aae](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/b8aae81d0131a71) renovate[bot])  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.40.1 ([f7355](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/f7355ba8f099dea) renovate[bot])  

### Dependency updates

- update forsakringskassan/.github digest to cbd74f1 ([33917](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/3391778a449982b) renovate[bot])  
- update forsakringskassan/.github digest to bfb01f7 ([299b2](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/299b2d7c0d31d0e) renovate[bot])  
### Other changes


## 1.1.5 (2026-09-22)

### Bug Fixes

-  migrate unassignOperativUppgift to management API client ([6d1ce](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/6d1ceed31e561e5) Ulf Slunga)  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.39.2 ([c9f27](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/c9f27152fa6ba4c) renovate[bot])  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.38.2 ([eb491](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/eb49172c9698886) renovate[bot])  

### Dependency updates

- update dependency org.apache.maven.plugins:maven-compiler-plugin to v3.16.0 ([d16dc](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/d16dc2604d2bf15) renovate[bot])  
- pin forsakringskassan/.github action to d1349e6 ([43e3f](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/43e3f86cbba637d) renovate[bot])  
### Other changes

**Update pom.xml**

* Co-authored-by: larpersso &lt;254442132+larpersso@users.noreply.github.com&gt; 

[73250](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/732504e1fa2c612) Ulf Slunga *2026-09-22 08:48:07*


## 1.1.4 (2026-08-11)

### Bug Fixes

-  add support for unassignOperativUppgift ([a189c](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/a189ca930c97b4c) Ulf Slunga)  

## 1.1.3 (2026-08-11)

### Bug Fixes

-  remove unused Idtyp model class ([3d7df](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/3d7df5b1e687a79) Ulf Slunga)  
-  bumping api ([3e277](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/3e277d2018cc051) Ulf Slunga)  
-  remove individer from CreateOperativUppgiftRequest ([f62ec](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/f62ec5960fe2674) Ulf Slunga)  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.37.3 ([8ad21](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/8ad21492f3ab3e0) renovate[bot])  

## 1.1.2 (2026-06-24)

### Bug Fixes

-  Close client instance ([012a2](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/012a2c6b8b202e8) Lars Persson)  
-  **deps**  update jersey monorepo to v3.1.12 ([f7758](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/f775874b730e4a9) renovate[bot])  

## 1.1.1 (2026-06-10)

### Bug Fixes

-  Bump rimfrost-service-oul-management-regler-openapi version ([4276a](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/4276a3976bbe16c) Lars Persson)  
-  Use rimfrost-service-oul-management-regler-openapi ([3e95c](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/3e95c0159cd33be) Lars Persson)  

## rimfrost-1.1 (2026-05-29)

### Bug Fixes

-  **deps**  update dependency org.immutables:value to v2.12.2 ([75f30](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/75f3014d223fc1b) renovate[bot])  

### Dependency updates

- update dependency org.immutables:value-processor to v2.12.2 ([4e629](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/4e62900d7619c2f) renovate[bot])  
- update dependency org.apache.maven.plugins:maven-compiler-plugin to v3.15.0 ([08ee7](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/08ee7fd9c4caf8f) renovate[bot])  
## 0.0.2 (2026-05-21)

### Bug Fixes

-  Add support for sending erbjudande information with create request ([88f78](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/88f7899e8d596ad) Lars Persson)  

### Other changes

**Configure renovate**


[60732](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/60732aaeb61d45e) Lars Persson *2026-05-21 14:06:19*


## 0.0.1 (2026-05-18)

### Bug Fixes

-  add tests ([7f3d2](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/7f3d2d413bb8ee7) Nils Elveros)  
-  removed unused logger ([d9ba9](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/d9ba9f6804912fb) Nils Elveros)  
-  add oul adapter ([53034](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/53034274bf35f88) Nils Elveros)  

### Other changes

**Add missing .mvn directory**


[82b66](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/82b66f500b9f4bf) Lars Persson *2026-05-12 14:15:10*

**Fix mvnw permissions**


[c64f8](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/c64f80b20a5ef63) Lars Persson *2026-05-12 14:12:15*

**Initial commit**


[ef83d](https://github.com/Forsakringskassan/rimfrost-framework-oul-adapter/commit/ef83d9f289a8cf8) NilsElveros *2026-05-12 08:12:37*


