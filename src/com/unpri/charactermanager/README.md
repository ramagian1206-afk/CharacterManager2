TP3 — Sprint #1
Implementasi dasar Character Manager menggunakan Java dengan class, object, constructor, enum, encapsulation, getter, setter, level up, mana, dan isAlive().

TP5 — Sprint #2
Pada tugas TP5, project Character Manager dikembangkan dengan menambahkan pengelolaan karakter melalui class CharacterManager. Fitur yang ditambahkan meliputi:

equals() untuk membandingkan karakter berdasarkan nama.
addCharacter() untuk menambahkan karakter.
findByName() untuk mencari karakter.
removeCharacter() untuk menghapus karakter.
getTotalCharacters() untuk menghitung karakter.
getAllCharacters() untuk mengembalikan salinan ArrayList.
getAverageLevel() untuk menghitung rata-rata level.
findByType() untuk mencari karakter berdasarkan jenis.
findStrongest() untuk mencari karakter dengan attack tertinggi.
Screenshot TP5
![Output TP5 Character Manager] (alt text alt text alt text)

Penjelasan Fitur Analitik
Fitur tambahan yang dibuat adalah findStrongest(). Method ini digunakan untuk mencari karakter dengan nilai attack tertinggi dari seluruh karakter yang tersimpan dalam CharacterManager.

Fitur ini berguna untuk mengetahui karakter yang memiliki kemampuan serangan paling tinggi. Method menggunakan getter getAttack() untuk mengambil nilai attack sehingga atribut tetap terlindungi melalui encapsulation.

Method mengembalikan null jika belum terdapat karakter dalam manager. Dengan demikian, program dapat menghindari error ketika melakukan pencarian pada ArrayList kosong.

Struktur Folder
CharacterManager/
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── Main.java
│               └── model/
│                   ├── Character.java
│                   ├── CharacterType.java
│                   └── CharacterManager.java
├── screenshot/
│   ├── ![alt text](<Screenshot 2026-12-04 150026.png>)
│   └── ![alt text](<Screenshot 2026-12-04 150038.png>)
└── README.md
Identitas Mahasiswa
Nama: [Rahmat Hinsah Surya Putra]
NIM: [253303621251]
Kelas: [SI PagiB]
Mata Kuliah: Java Visual

Google Docs TP5
[https://docs.google.com/document/d/1U3hpXcdxr9esQDYQ1wy4motyVTr7KuZ83ZJXvpA68B4/edit?usp=sharing]