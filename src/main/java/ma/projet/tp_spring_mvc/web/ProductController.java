package ma.projet.tp_spring_mvc.web;

import jakarta.validation.Valid;
import ma.projet.tp_spring_mvc.entities.Product;
import ma.projet.tp_spring_mvc.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
public class ProductController {

    private ProductRepository productRepository;

    // ── Liste des produits avec recherche et pagination ──
    @GetMapping("/products")
    public String listProducts(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            Model model) {
        Page<Product> products = productRepository
                .findByNameContains(keyword, PageRequest.of(page, size));
        model.addAttribute("products", products.getContent());
        model.addAttribute("pages", new int[products.getTotalPages()]);
        model.addAttribute("currentPage", page);
        model.addAttribute("keyword", keyword);
        return "products";
    }

    // ── Supprimer un produit ──
    @GetMapping("/deleteProduct")
    public String deleteProduct(
            @RequestParam Long id,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page) {
        productRepository.deleteById(id);
        return "redirect:/products?page=" + page + "&keyword=" + keyword;
    }

    // ── Formulaire nouveau produit ──
    @GetMapping("/formProduct")
    public String formProduct(Model model) {
        model.addAttribute("product", new Product());
        return "formProduct";
    }

    // ── Sauvegarder un produit (ajout ou modification) ──
    @PostMapping("/saveProduct")
    public String saveProduct(
            @Valid Product product,
            BindingResult result) {
        if (result.hasErrors()) return "formProduct";
        productRepository.save(product);
        return "redirect:/products";
    }

    // ── Formulaire modification produit ──
    @GetMapping("/editProduct")
    public String editProduct(
            @RequestParam Long id,
            Model model) {
        Product product = productRepository.findById(id).orElseThrow();
        model.addAttribute("product", product);
        return "formProduct";
    }

    // ── Page login ──
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // ── Page accès refusé ──
    @GetMapping("/notAuthorized")
    public String notAuthorized() {
        return "notAuthorized";
    }

    // ── Redirection racine ──
    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }
}