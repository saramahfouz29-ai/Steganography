import java.io.FileInputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nSelect an operation:");
            System.out.println("1. Hide a message inside an image");
            System.out.println("2. Extract a message from an image");
            System.out.println("3. Exit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine();
            try {
                if (choice.equals("1")) {
                    System.out.print("Enter the name of the original image (e.g., test.bmp): ");
                    String originalImage = scanner.nextLine();
                    FileInputStream fis = new FileInputStream(originalImage);
                    byte[] header = new byte[54];
                    fis.read(header);
                    byte[] pixels = fis.readAllBytes();
                    fis.close();
                    System.out.print("Enter the secret message to hide: ");
                    String userInput = scanner.nextLine();
                    String secretMessage = userInput + '\0';
                    byte[] messageBytes = secretMessage.getBytes();

                    if (pixels.length < messageBytes.length * 8) {
                        System.out.println("Error: Image is too small for this message!");
                        continue; // This skips the rest of the code and goes back to the main menu
                    }
                    int pixelTracker = 0;
                    for (int i = 0; i < messageBytes.length; i++) {
                        byte currentByte = messageBytes[i];
                        for (int bit = 7; bit >= 0; bit--) {
                            int secretBit = (currentByte >> bit) & 1;
                            pixels[pixelTracker] = (byte) ((pixels[pixelTracker] & 0xFE) | secretBit);
                            pixelTracker++;
                        }
                    }
                    System.out.print("Enter a name for the new secret image (e.g., output.bmp): ");
                    String newImage = scanner.nextLine();
                    java.io.FileOutputStream fos = new java.io.FileOutputStream(newImage);
                    fos.write(header);
                    fos.write(pixels);
                    fos.close();

                    System.out.println("Success! Message hidden and saved as " + newImage);
                }
                else if (choice.equals("2")) {
                    System.out.print("Enter the name of the image to scan: ");
                    String targetImage = scanner.nextLine();

                    java.io.FileInputStream fisExtract = new java.io.FileInputStream(targetImage);
                    fisExtract.skip(54);
                    StringBuilder decodedMessage = new StringBuilder();
                    while (true) {
                        int rebuiltLetter = 0;
                        for (int bit = 7; bit >= 0; bit--) {
                            int pixel = fisExtract.read();

                            if (pixel == -1) break;

                            int secretBit = pixel & 1;
                            rebuiltLetter = rebuiltLetter | (secretBit << bit);
                        }
                        char decodedChar = (char) rebuiltLetter;
                        if (decodedChar == '\0') {
                            break;
                        }
                        decodedMessage.append(decodedChar);
                    }
                    fisExtract.close();
                    System.out.println("Message successfully extracted: " + decodedMessage.toString());
                }
                else if (choice.equals("3")) {
                    System.out.println("Shutting down the engine.");
                    running = false; // This breaks the while loop and ends the program
                } else {
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                }
            } catch (Exception e) {
                System.out.println("Error: Unable to open the file.");
                System.out.println("Please check the file name and ensure it exists in the project directory.");
            }
        }
        scanner.close();
    }
}

