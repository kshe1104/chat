# Spring Boot WebSocket 채팅 
> 간단한 실시간 채팅 애플리케이션입니다. Spring Boot + STOMP + WebSocket으로 구현했습니다.

## 🚀 빠른 시작
bash
## 1. Gradle 빌드 & 실행
./gradlew bootRun

## 2. 브라우저 2개 열기
http://localhost:8080

## 3. 각각 다른 이름으로 메시지 주고받기
##📱 데모 동작
이름 입력 → 메시지 입력 → 보내기 <br>

다른 탭/브라우저에서 실시간으로 메시지 확인 <br>

서버 재시작 → 메시지 기록 사라짐  <br>

----
## 🛠 기술 스택
* Frontend : HTML + Vanilla JS + SockJS + STOMP.js
* Backend : Spring Boot 3.x + WebSocket + STOMP
* Database : 없음 (메모리)

## 📁 프로젝트 구조
src/main/java/com/example/chat/<br>
├── ChatApplication.java      # Spring Boot 메인<br>
├── WebSocketConfig.java      # WebSocket/STOMP 설정<br>
├── ChatMessageDto.java       # 메시지 DTO<br>
└── ChatMessageHandler.java   # 채팅 메시지 처리<br>

## 🎯 핵심 개념
/ws-chat : WebSocket 연결 엔드포인트

/app/chat.send : 메시지 전송 경로

/topic/chat : 메시지 수신 토픽 (브로드캐스트)

클라이언트 → /app/chat.send → Handler → /topic/chat → 모든 클라이언트


## 🔧 의존성 (build.gradle)

```implementation 'org.springframework.boot:spring-boot-starter-websocket'```

## 🎓 학습 포인트
`@EnableWebSocketMessageBroker`로 STOMP 활성화

`@MessageMapping`으로 메시지 라우팅

`SimpMessagingTemplate`으로 브로드캐스트

`SockJS`로 브라우저 호환성 확보

## 🚀 확장 아이디어

✅ 현재: 단일 채팅방<br>
🔜 다음: 여러 채팅방 (roomId 추가)<br>
🔜 JWT 인증 연동<br>
🔜 Redis로 메시지 퍼시스턴스<br>
🔜 채팅방 CRUD API<br>

### 💼 포트폴리오 활용
면접 질문 대비:

"실시간 기능을 어떻게 구현했나요?"

"WebSocket과 HTTP의 차이는?"

"STOMP 프로토콜이 뭔가요?"

"소켓과 웹소켓의 차이점은 뭔가요?"
