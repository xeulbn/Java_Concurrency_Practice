# Java Concurrency Practice

Java 동시성 프로그래밍을 깊이 있게 이해하기 위해  
**Anm Bazlur Rahman - Modern Java Concurrency Programming**을 기반으로  
실습 코드와 실험 결과를 정리한 프로젝트입니다.

이 프로젝트는 Java의 **Thread 모델, Executor Framework, CompletableFuture, Virtual Thread** 등  
동시성 처리 방식의 동작 원리를 직접 구현하고 비교하는 것을 목표로 합니다.

---

# Motivation

저의 경우 비동기 코드를 사용할 때 내부 동작을 충분히 이해하지 못한 채 사용한다는 느낌을 많이 받았습니다.

이 프로젝트는 다음 질문에 답하기 위해 시작되었습니다.

- Thread는 실제로 어떻게 생성되고 관리되는가?
- ExecutorService는 왜 Thread Pool을 사용하는가?
- CompletableFuture는 어떤 방식으로 비동기 작업을 처리하는가?
- Virtual Thread는 기존 Thread 모델과 무엇이 다른가?

---

# Project Structure


src/main/java/com


각 패키지는 Java 동시성 모델의 핵심 개념을 실습 코드로 정리합니다.

---

# Concurrency Model Overview

Java 동시성 처리 방식은 크게 다음과 같이 발전했습니다.


Single Thread
↓

Thread API
↓

Executor Framework
↓

CompletableFuture
↓

Virtual Thread (Project Loom)


---

# 1. Thread Creation

Java에서 Thread는 크게 두 가지 방식으로 생성할 수 있습니다.

### Thread class



### References

Modern Java Concurrency Programming - Anm Bazlur Rahman

### Author
Seulbin Kang
Backend Developer