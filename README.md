# 🚀 Spring Boot on Kubernetes Practice

Dự án thực hành triển khai ứng dụng microservices với **Spring Boot** lên nền tảng **Kubernetes (K8s)**. Nội dung dựa trên hướng dẫn chính thức từ [Spring.io](https://spring.io/guides/topicals/spring-on-kubernetes) và bài tập thực hành Web + MySQL.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Docker_Desktop-blue)

---

## Giới thiệu hệ thống

Hệ thống bao gồm 2 services chính:
1.  **spring-k8s**: Service backend nội bộ, trả về thông điệp chào mừng.
2.  **caller**: Service frontend (public), gọi tới `hello-spring-k8s` và hiển thị kết quả cho người dùng cuối.

Kiến trúc triển khai trên Kubernetes sử dụng Docker Desktop.

---

## Cài đặt và Build Image

Sử dụng **Cloud Native Buildpacks** để tạo Docker image trực tiếp từ mã nguồn Java mà không cần viết Dockerfile thủ công.

Lệnh build image cho service `hello-spring-k8s`:

./mvnw spring-boot:build-image -Dspring-boot.build-image.imageName=spring-k8s/hello-spring-k8s

<img width="530" height="32" alt="image" src="https://github.com/user-attachments/assets/b488e754-0585-4951-812e-efccdfc98e9b" />

Sau đó chạy "kubectl get pods" để xem đã chạy chưa:

<img width="512" height="31" alt="image" src="https://github.com/user-attachments/assets/abdbfa4e-0126-4487-9561-1d815fe63779" />

---
### Cấu hình và Triển khai Service Public (Caller)

Để ứng dụng có thể truy cập được từ bên ngoài, chúng ta cần tạo các manifest cho Kubernetes trong thư mục `k8s`:
1.  **`03-caller-deployment.yaml`**: Định nghĩa cách triển khai Pods.
2.  **`04-caller-service.yaml`**: Định nghĩa Service để expose ứng dụng.

> **Lưu ý về Service Type:** Chúng ta sử dụng loại `LoadBalancer`.
> * Trên môi trường Cloud (AWS, GKE): K8s sẽ yêu cầu nhà cung cấp cấp một Public IP thực.
> * Trên **Docker Desktop**: K8s sẽ tự động map port ra `localhost`, giúp bạn truy cập trực tiếp từ trình duyệt máy tính.

**Lệnh triển khai:**
Thực thi các lệnh sau để áp dụng cấu hình vào cluster:

kubectl apply -f 03-caller-deployment.yaml
kubectl apply -f 04-caller-service.yaml

<img width="535" height="53" alt="image" src="https://github.com/user-attachments/assets/37148f94-0f3e-413f-875a-6835a81d1154" />

Docker Desktop

<img width="412" height="187" alt="image" src="https://github.com/user-attachments/assets/5d940b11-e446-43ce-b47e-de70ac7dcb5a" />



