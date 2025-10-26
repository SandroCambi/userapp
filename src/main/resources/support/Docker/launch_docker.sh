docker image build -t userapp:latest -f dockerfile .

docker run -dp 127.0.0.1:8080:8080/tcp userapp:latest
