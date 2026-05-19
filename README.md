# LSB Steganography in Java

## Overview
This project hides secret messages inside BMP images using Least Significant Bit (LSB) steganography.

---

## Features
- Hide messages inside `.bmp` images
- Extract hidden messages using LSB decoding
- Console-based interface
- Bitwise manipulation of image pixels

---

## How It Works
The system modifies the least significant bit of each pixel byte to store message data without visibly changing the image.

---

## Planned Improvements
- Add AES encryption for secure payloads
- Improve BMP file validation (remove fixed 54-byte assumption)
- Add password-based message protection
- Improve embedding randomness for security

---

## Technologies Used
- Java
- File I/O
- Bitwise operations

---

## Educational Purpose
This project was created to understand:
- Steganography techniques
- Bit-level data manipulation
- Basic cybersecurity concepts
