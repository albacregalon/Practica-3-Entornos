class Article {
    public String nom;
    public int diesPerVendre;
    public int qualitat;

    public Article(String nom, int diesPerVendre, int qualitat) {
        this.nom = nom;
        this.diesPerVendre = diesPerVendre;
        this.qualitat = qualitat;
    }
}

class Magatzem {
    Article[] articles;

    public Magatzem(Article[] articles) {
        this.articles = articles;
    }

    public void actualitzarEstat() {
        for (int i = 0; i < articles.length; i++) {
            actualitzarArticle(articles[i]);
        }
    }

    private void actualitzarArticle(Article article) {
        // Regla d'or: El Martell de Thor és immutable, no fem res.
        if (article.nom.equals("Martell de Thor (Llegendari)")) {
            return; 
        }

        // 1. Actualitzem els dies per vendre de la resta d'articles
        article.diesPerVendre--;

        // 2. Deleguem la lògica de la qualitat segons el tipus d'article
        switch (article.nom) {
            case "Formatge Gidurat":
                actualitzarFormatge(article);
                break;
                
            case "Entrades per al Concert del Trobador":
                actualitzarEntrades(article);
                break;
                
            default:
                actualitzarArticleNormal(article);
                break;
        }

        // 3. Assegurem els límits de qualitat (0 <= qualitat <= 50)
        if (article.qualitat < 0) {
            article.qualitat = 0;
        }
        if (article.qualitat > 50) {
            article.qualitat = 50;
        }
    }

    private void actualitzarFormatge(Article article) {
        if (article.diesPerVendre < 0) {
            article.qualitat += 2; 
        } else {
            article.qualitat += 1;
        }
    }

    private void actualitzarEntrades(Article article) {
        if (article.diesPerVendre < 0) {
            article.qualitat = 0; 
        } else if (article.diesPerVendre <= 5) { // Corregido con <=
            article.qualitat += 3; 
        } else if (article.diesPerVendre <= 10) { // Corregido con <=
            article.qualitat += 2; 
        } else {
            article.qualitat += 1; 
        }
    }

    private void actualitzarArticleNormal(Article article) {
        if (article.diesPerVendre < 0) {
            article.qualitat -= 2; 
        } else {
            article.qualitat -= 1;
        }
    }
}

// Clase principal para que el proyecto compile y tenga un punto de ejecución
public class App {
    public static void main(String[] args) {
        System.out.println("Sistema del Magatzem funcionant correctament.");
    }
}