# 🖼️ LOGO TOOL (Java)

A simple Java desktop application that automatically adds a logo (watermark) to multiple images in one click.

##  Features

- Add logo to multiple images at once
- Supports PNG, JPG, JPEG, GIF and JFIF formats
- Resize logo using configuration
- Choose logo position
- Adjustable X and Y margins
- output-images/ (Automatically created when the application runs)
- Preserves image transparency where possible

---

## 📂 Project Structure

```
LOGO-TOOL/
│
├── src/
│   └── LOGO_Class.java
│
├── AddLogo/
│   └── logo.png
│
├── Insert-images/
│   └── input images
│
├── output-images/
│   └── processed images
│
├── config.txt
├── manifest.txt
└── README.md
```

---

## ⚙️ Configuration

The application reads settings from `config.txt`.

Example:

```properties
logoWidth=120
logoHeight=90
position=top-right
marginX=10
marginY=10
```

### Available Positions

- top-left
- top-right
- bottom-left
- bottom-right
- center

---

## 📥 Input

### Logo

Place one logo image inside:

```
AddLogo/
```

Supported formats:

- PNG
- JPG
- JPEG
- GIF
- JFIF

---

### Images

Place all images inside:

```
Insert-images/
```

The program processes every supported image automatically.

---

## 📤 Output

Processed images are saved in:

```
output-images/
```


## 🛠️ Technologies Used

- Java
- Java AWT
- BufferedImage
- Graphics2D
- ImageIO
- Java Properties API

---

## 📸 Supported Image Formats

- PNG
- JPG
- JPEG
- GIF
- JFIF

---

## 👨‍💻 Author

**Amandeep Kaur**


