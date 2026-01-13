#!/bin/bash
# Install Java 17 on Amazon Linux 2023
sudo yum update -y
sudo yum install java-17-amazon-corretto -y
java -version
echo "Java 17 installation complete."
