package com.example.demo.services;

import com.example.demo.models.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void addProduct(Product product) {
        Optional<Product> existingProduct = productRepository.findByName(product.getName());
        if (existingProduct.isPresent()) {
            Product updatedProduct = existingProduct.get();
            updatedProduct.setDescription(product.getDescription());
            updatedProduct.setPrice(product.getPrice());
            updatedProduct.setVolumeNumber(product.getVolumeNumber());
            updatedProduct.setAuthor(product.getAuthor());
            updatedProduct.setPublisher(product.getPublisher());
            updatedProduct.setGenre(product.getGenre());
            updatedProduct.setImage(product.getImage());
            updatedProduct.setQuantity(product.getQuantity());
            productRepository.save(updatedProduct);
        } else {
            productRepository.save(product);
        }
    }

    public Product getProductByName(String name) {
        return productRepository.findByName(name).orElseThrow(() -> new RuntimeException("Product not found"));
    }
    
    @PostConstruct
    public void initializeSampleData() {

        addProduct(new Product("Naruto", "Meet Naruto Uzumaki, a mischievous ninja-in-training with dreams of becoming the strongest ninja and earning the title of Hokage, the leader of his village. But Naruto has a secret—he is the host of the Nine-Tailed Fox, a powerful demon that attacked the village years ago. Shunned by the villagers, Naruto is determined to prove himself and show everyone that he is more than just the demon inside him. Follow Naruto as he begins his journey, makes new friends, and faces his first challenges as a ninja!",
        9.99, 1, "Masashi Kishimoto", "Shueisha", "Shonen", "naruto-vol1.jpg"));
        addProduct(new Product("One Piece", "Join Monkey D. Luffy and his swashbuckling crew in their search for the ultimate treasure, One Piece! As a child, Monkey D. Luffy dreamed of becoming King of the Pirates. But his life changed when he accidentally gained the power to stretch like rubber... at the cost of never being able to swim again! Years later, Luffy sets off in search of the 'One Piece,' said to be the greatest treasure in the world. With his straw hat and unshakable determination, Luffy begins his epic adventure to gather a crew, sail the Grand Line, and claim the title of Pirate King!",
        12.99, 1, "Eiichiro Oda", "Shueisha", "Shonen", "one-piece-vol1.jpg"));
        addProduct(new Product("Attack on Titan", "Humanity is on the brink of extinction, forced to live behind massive walls to protect themselves from the Titans, giant humanoid creatures that devour humans without reason. Eren Yeager, a young boy who dreams of freedom, vows to destroy every last Titan after his hometown is destroyed and his mother is killed. But when Eren gains the mysterious power to transform into a Titan himself, he must decide whether to use his newfound abilities to protect humanity... or destroy it. The battle for survival begins here!",
        14.99, 1, "Hajime Isayama", "Kodansha", "Seinen", "attack-on-titan-vol1.jpg"));
        addProduct(new Product("Bleach", "Ichigo Kurosaki is no ordinary teenager—he can see ghosts. But his life takes a dramatic turn when he meets Rukia Kuchiki, a Soul Reaper tasked with defending humans from evil spirits called Hollows. When Rukia is injured in battle, she transfers her powers to Ichigo, turning him into a substitute Soul Reaper. Now, Ichigo must balance his high school life with his new duties as a protector of the living world. But as he faces powerful enemies, Ichigo begins to uncover the truth about his own mysterious powers...",
        10.99, 1, "Tite Kubo", "Shueisha", "Shonen", "bleach-vol1.jpg"));
        addProduct(new Product("Dragon Ball", "Meet Goku, a young boy with a monkey tail and incredible strength, living alone in the wilderness. His life changes when he meets Bulma, a brilliant scientist searching for the magical Dragon Balls, which can grant any wish when gathered. Together, they embark on an adventure to find all seven Dragon Balls, encountering friends and foes along the way. From martial arts tournaments to battles with powerful villains, Goku's journey to become the strongest fighter in the world begins here!",
        8.99, 1, "Akira Toriyama", "Shueisha", "Shonen", "dragon-ball-vol1.jpg"));
        addProduct(new Product("Dragon Ball Z", "Five years after the events of Dragon Ball, Goku is now an adult with a family. But peace is short-lived when a mysterious warrior named Raditz arrives on Earth, claiming to be Goku's long-lost brother. Raditz reveals that Goku is actually a Saiyan, a member of a powerful alien race, and that he was sent to Earth to conquer it. Now, Goku must team up with his former enemy, Piccolo, to defeat Raditz and protect his loved ones. The epic saga of Dragon Ball Z begins!",
        11.99, 1, "Akira Toriyama", "Shueisha", "Shonen", "dragon-ballz-vol1.jpg"));
        addProduct(new Product("Dragon Ball Super", "After the defeat of Majin Buu, peace has returned to Earth. But Goku's life as a radish farmer is interrupted when Beerus, the God of Destruction, awakens from his slumber and threatens to destroy the planet. To save Earth, Goku must achieve the power of a Super Saiyan God and challenge Beerus in an epic battle. Meanwhile, new threats emerge from across the multiverse, testing Goku and his friends like never before. The next chapter in the Dragon Ball saga begins here!",
        13.99, 1, "Akira Toriyama", "Shueisha", "Shonen", "dragon-ball-super-vol1.jpg"));
        addProduct(new Product("Jujutsu Kaisen", "Yuji Itadori is a high school student with extraordinary physical abilities but a lack of interest in anything beyond hanging out with his friends. But when he stumbles upon a cursed object, his life takes a dark turn. To save his friends from a cursed spirit, Yuji swallows the object, which turns out to be a finger belonging to Sukuna, the King of Curses. Now, Yuji is thrust into the world of Jujutsu Sorcerers, where he must learn to control Sukuna's power while battling terrifying curses. The fight for survival begins!",
        15.99, 1, "Gege Akutami", "Shueisha", "Shonen", "jjk-vol1.jpg"));
        addProduct(new Product("Fire Force", "In a world where spontaneous human combustion turns people into deadly Infernals, the Fire Force is tasked with extinguishing these threats and uncovering the truth behind the phenomenon. Shinra Kusakabe, a young man with the ability to ignite his feet and move at incredible speeds, joins the Fire Force to become a hero. But as Shinra uncovers dark secrets about his past and the nature of the Infernals, he begins to question everything he knows. The battle to save humanity from the flames begins here!",
        12.99, 1, "Atsushi Ohkubo", "Kodansha", "Shonen", "fire-force-vol1.jpg"));
        addProduct(new Product("My Hero Academia", "In a world where nearly everyone has superpowers called Quirks, Izuku Midoriya dreams of becoming a hero despite being born Quirkless. But when he meets his idol, the legendary hero All Might, Izuku's life changes forever. All Might passes his Quirk, One For All, to Izuku, giving him the power to pursue his dream. Now, Izuku must train at U.A. High School, a prestigious academy for aspiring heroes, and learn to control his newfound abilities. The journey to become the greatest hero begins here!",
        14.99, 1, "Kohei Horikoshi", "Shueisha", "Shonen", "mha-vol1.jpg"));
        addProduct(new Product("Hunter x Hunter", "Gon Freecss is a young boy living on a remote island, unaware that his father, Ging, is one of the world's greatest Hunters—elite individuals who track down treasures, rare beasts, and even other people. When Gon learns the truth, he sets out to become a Hunter himself and find his father. But the path to becoming a Hunter is fraught with danger, as Gon must pass a series of deadly tests and face powerful opponents. The adventure of a lifetime begins here!",
        16.99, 1, "Yoshihiro Togashi", "Shueisha", "Shonen", "hxh-vol1.jpg"));
    }

    public void clearDatabase() {
    productRepository.deleteAll();
}
}
