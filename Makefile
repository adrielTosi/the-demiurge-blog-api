.PHONY: local test build db-up db-down

local:
	./mvnw spring-boot:run -Dspring-boot.run.profiles=local

test:
	./mvnw test -Dspring.profiles.active=local

build:
	./mvnw clean package -Dspring.profiles.active=local

db-up:
	docker compose up -d

db-down:
	docker compose down