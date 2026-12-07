package fr.cours.todo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

/**
 * @QuarkusTest démarre l'application (très vite !) et REST Assured envoie
 * de vraies requêtes HTTP.
 */
@QuarkusTest
class TacheResourceTest {

    @Test
    void creer_puis_terminer_une_tache() {
        Integer id = given()
                .contentType(ContentType.JSON)
                .body("{\"titre\": \"Découvrir Quarkus\"}")
            .when()
                .post("/api/taches")
            .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("terminee", equalTo(false))
                .extract().path("id");

        given()
            .when()
                .put("/api/taches/" + id + "/terminer")
            .then()
                .statusCode(200)
                .body("terminee", equalTo(true));
    }

    @Test
    void un_titre_vide_est_refuse() {
        given()
                .contentType(ContentType.JSON)
                .body("{\"titre\": \"\"}")
            .when()
                .post("/api/taches")
            .then()
                .statusCode(400);
    }

    @Test
    void une_tache_inexistante_renvoie_404() {
        given().when().get("/api/taches/999999").then().statusCode(404);
    }
}
