import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Properties;

public class LOGO_Class {

    // Standard output image size
    private static final int STANDARD_WIDTH = 800;
    private static final int STANDARD_HEIGHT = 600;

    public static void main(String[] args) {
        try {

            /* ================= CONFIG LOAD ================= */

            Properties prop = new Properties();
            File configFile = new File("config.txt");

            if (!configFile.exists()) {
                createDefaultConfig(configFile);
            }

            prop.load(new FileInputStream(configFile));

            int logoWidth = Integer.parseInt(prop.getProperty("logoWidth"));
            int logoHeight = Integer.parseInt(prop.getProperty("logoHeight"));
            String position = prop.getProperty("position");
            int marginX = Integer.parseInt(prop.getProperty("marginX"));
            int marginY = Integer.parseInt(prop.getProperty("marginY"));

            /* ================= FOLDERS ================= */

            File logoFolder = new File("AddLogo");
            File inputFolder = new File("Insert-images");
            File outputFolder = new File("output-images");

            logoFolder.mkdirs();
            inputFolder.mkdirs();
            outputFolder.mkdirs();

            /* ================= LOAD LOGO ================= */

            File[] logoFiles = logoFolder.listFiles((dir, name) -> {
                String lower = name.toLowerCase();
                return lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg") ||
                        lower.endsWith(".gif") || lower.endsWith(".jfif");
            });


            if (logoFiles == null || logoFiles.length == 0) {
                System.out.println("❌ Please put a logo image inside 'AddLogo' folder");
                return;
            }

            BufferedImage logo = ImageIO.read(logoFiles[0]);

            /* ================= PROCESS IMAGES ================= */

            File[] imageFiles = inputFolder.listFiles((dir, name) -> {
                String lower = name.toLowerCase();
                return lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg") ||
                        lower.endsWith(".gif") || lower.endsWith(".jfif");
            });

            if (imageFiles == null || imageFiles.length == 0) {
                System.out.println("❌ No images found in Insert-images folder");
                return;
            }

            for (File imageFile : imageFiles) {

                BufferedImage original = ImageIO.read(imageFile);
                if (original == null) continue;

                // Determine image type based on transparency
                int type = original.getColorModel().hasAlpha() ? BufferedImage.TYPE_INT_ARGB : BufferedImage.TYPE_INT_RGB;

                BufferedImage output = new BufferedImage(
                        STANDARD_WIDTH,
                        STANDARD_HEIGHT,
                        type
                );

                Graphics2D g = output.createGraphics();
                g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g.drawImage(original, 0, 0, STANDARD_WIDTH, STANDARD_HEIGHT, null);

                /* ========== POSITION CALCULATION ========== */
                int x = 0, y = 0;
                switch (position.toLowerCase()) {

                    case "top-left":
                        x = marginX; y = marginY;
                        break;

                    case "top-right":
                        x = STANDARD_WIDTH - logoWidth - marginX; y = marginY;
                        break;

                    case "bottom-left":
                        x = marginX; y = STANDARD_HEIGHT - logoHeight - marginY;
                        break;

                    case "bottom-right":
                        x = STANDARD_WIDTH - logoWidth - marginX; y = STANDARD_HEIGHT - logoHeight - marginY;
                        break;

                    case "center":
                        x = (STANDARD_WIDTH - logoWidth) / 2; y = (STANDARD_HEIGHT - logoHeight) / 2;
                        break;

                    default:
                        x = STANDARD_WIDTH - logoWidth - marginX; y = marginY;

                }

                /* ========== DRAW LOGO ========== */
                g.drawImage(logo, x, y, logoWidth, logoHeight, null);
                g.dispose();

                /* ========== SAVE IMAGE (SAFE FORMAT) ========== */
                String fileName = imageFile.getName();
                String ext = "png"; // Safe default
                int dotIndex = fileName.lastIndexOf('.');
                if (dotIndex > 0) {
                    ext = fileName.substring(dotIndex + 1).toLowerCase();
                    if (!ImageIO.getImageWritersByFormatName(ext).hasNext()) {
                        ext = "png"; // fallback
                    }
                }

                File outputFile = new File(outputFolder, fileName);
                ImageIO.write(output, ext, outputFile);

                System.out.println("✅ Logo added -> " + fileName);
            }

            System.out.println("All images processed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private static void createDefaultConfig(File file) throws IOException {
        PrintWriter pw = new PrintWriter(file);
        pw.println("logoWidth=120");
        pw.println("logoHeight=90");
        pw.println("position=top-right");
        pw.println("marginX=10");
        pw.println("marginY=10");
        pw.close();
    }
}
