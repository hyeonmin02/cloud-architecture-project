# ☁️ 클라우드_아키텍처 설계 & 배포 과제
![AWS](https://img.shields.io/badge/AWS-Cloud-orange)
![SpringBoot](https://img.shields.io/badge/SpringBoot-3.x-green)
---
## 💰 LV 0 - 요금 폭탄 방지 AWS Budget 설정
- #### AWS Budgets에서 월 예산을 **$100** 로 설정
- #### 예산의 80% 도달 시 이메일 알림이 오도록 설정
- ### Budget 설정 화면
  <img width="931" height="810" alt="예산 알림 설정 " src="https://github.com/user-attachments/assets/92c4da23-bb80-488d-823d-783ffd38a282" />

- ### 현재 Budget 상태
<img width="1291" height="693" alt="내 budget" src="https://github.com/user-attachments/assets/aafd1d3f-a465-43d0-8944-61849bbcd97b" />

---

## 🚀 LV 1 - 네트워크 구축 및 핵심 기능 배포

### 설정 완료된 EC2의 퍼블릭 IP: 3.36.113.200
<img width="823" height="752" alt="ec2 인스턴스 생성" src="https://github.com/user-attachments/assets/0f4afa27-dbbe-4990-b81c-0d291d92ca57" />

### 상태검증 Json 출력화면
<img width="705" height="160" alt="설정완료됨" src="https://github.com/user-attachments/assets/0a455e42-2e3b-400f-8e04-e5173340f96e" />

---

## 🗄️ LV 2 - DB 분리 및 보안 연결하기 

### AWS 콘솔 > RDS > 보안 그룹 > [인바운드 규칙]
<img width="1797" height="898" alt="체이닝 성공" src="https://github.com/user-attachments/assets/bb08f433-e8b6-42fd-8493-94eaddbbf66b" />
<img width="1637" height="355" alt="체이닝 성공한 보안그룹 인바운드 규칙" src="https://github.com/user-attachments/assets/6f41ff12-da64-4833-8ea2-125ff69ab7d9" />

### parameter store DB규칙 값 출력화면

<img width="579" height="592" alt="파라미터 EC2 접속 후 응답값" src="https://github.com/user-attachments/assets/7c5fa1db-500b-489a-af40-9d81ffc92c85" />

### 🔗 [/actuator/info URL](http://3.36.113.200:8080/actuator/info)

<img width="418" height="166" alt="image" src="https://github.com/user-attachments/assets/55d6357a-865a-40c0-8179-4c1176dd1f2e" />


---

## 🖼️ LV 3 - 프로필 사진 기능 추가와 권한 관리
### 발급받은 Presigned URL 1개와 해당 URL의 만료 시간
#### 생성 시간: 2026-03-11 23:16:31 (KST)
#### 만료 시간: 2026-03-18 23:16:31 (KST)
#### 유효기간: 7일 (604800초)

### 🖼️ [프로필 이미지 다운로드](https://cloudarchitecture-hyeonmin-files.s3.ap-northeast-2.amazonaws.com/uploads/1/dbec657f-1d06-408c-a308-6c2692b777c7.png?X-Amz-Security-Token=IQoJb3JpZ2luX2VjEJb%2F%2F%2F%2F%2F%2F%2F%2F%2F%2FwEaDmFwLW5vcnRoZWFzdC0yIkgwRgIhANA2u9BYygpKZiNfVCstxVCUDsD79DuenLKna6aBcalkAiEAjDHgaN2EKTc32LG%2BzGxoFpNeTomVy0jZRnOCVT%2BAI6wqyQUIXxAAGgwxMjgwNTU5OTA5MjgiDFDEFVw4fIEPyPjvWCqmBZCsQE%2Fe94u4DngfW1X0YPGxp0P1YJWmVbufZbTZVo5XSf8kCeMp%2F%2Bx9THcECC1FD3DZYXlrlS6LdhEQzj%2Fn1C3%2F9qqZ5Y8dBhQ77GazI3qAqXKw4%2FGTsKbDFA4HDtPer4hvT29gNRiwMgxnBuqxRp%2B7%2Bgvio8cGTQ7IeKE%2FG0ggph0XM9YqBjXiZtGQedCsehgyuHVhaZhFbHH7mxTx2R3tDWLBReQWO4%2BdwLitEzVFa5TEr6i3ptGES%2BrP3tV5znBHiiesVtm0XeKB0Yk4kj86dSTQA3ZFLpE7U8FVWrRsbzFHLDaJa3a4soWMxL5Vk1oSVV1ycwEt7PmHdi%2FHNMnO3Rz6Ii%2FxuMoBPBdm31XeSQNGFvlMXG1aCFzg%2F7jHgjEBRpnqois%2Fui7w1outwq6tjybBYeVkAlERwFa3achVF2Ikjt8B%2Fj43Ph6BMepBtik5sVZRKO7lIOn6RyKt9T2USi5jFhWjDafeCXu71ahhEeiI2T%2FKJnPwERmeM5uYVliXgCij4DbOvXHg28SM0c13P1ujyAOzA6zxmMIUbQUYuywjRZmx875CDkhO7NvwizT9bkqflbEb4QiDwJyaO209Z9sk7BoagW1rEfdKc9kNJ7PjJA1Bk9jGgYKQFdZ33advnHjuS9HXaIFID8wf2jGwx8IOlpuKmWweQvwMibF3r0PC849FofDlLCPUtwKKc8QVwgB5B%2FIfXKBkCVRp7CvwIzUK5x0Mdf8Wr8Xh4SwgRcYNofHSdmF%2FJGjKzzH9X6C1Y4oUXOlazwCFZSZhP8I4FH56vc%2BBXzNmuFVGRJo2DcvNN5%2BJEomJMfvhj7X1JvX4nz3GcWxbtWYqMOvhZQOCPXXKPW%2BHLhlZhmyhBM9Kb1KRKNzEArfFN0RoAPm9IGnQ%2FzVD4TCK6sXNBjqwAbiSVvNeQaohQTjORtxpC%2BLuscgsUZeRWNGH%2FNRLCK1MuOZvqz%2Fu%2FkKZ4oBh2ISQLZn6xei9zo1fefuaXthlAw46ZQJ79S6K4ozfzi%2BhxCXp1eW7Xfwh8UzEtnswarfRUQKOuU1bga7u8j1X7FIsNxF6F1ncWrS1eKMZBngqwJictUaftn2ycX2pt56ZnqCS9To%2Bh7vyDessjyahuGoG0lFHjNYrMhs4Ma2n4coqcWz2&X-Amz-Algorithm=AWS4-HMAC-SHA256&X-Amz-Date=20260311T141631Z&X-Amz-SignedHeaders=host&X-Amz-Credential=ASIAR3UF3LKINFVDGJAI%2F20260311%2Fap-northeast-2%2Fs3%2Faws4_request&X-Amz-Expires=604800&X-Amz-Signature=c730c44ba76566151a3bd47b9fb55c5de2552277e31168fe24730f898ecddbd8)

