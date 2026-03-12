FROM eclipse-temurin:17
WORKDIR /app
COPY PalindromeNumber.java .
RUN javac PalindromeNumber.java
CMD ["java", "PalindromeNumber"]
