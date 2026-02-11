package dao;

import enums.Category;
import models.Model;

import java.util.ArrayList;
import java.util.List;

public interface DAO {
    List<Model> addModel(Model model); // добавить товар
    List<Model> getAllModel(); // получить список всех товаров
    void deleteModelsById(int id); // — удалить товар по id
    Model searchArticle(int article); // — поиск по артикулу
    List<Model> categoryChoice(Category category); // — получить товары по категории
    List<Model> sortByPrice(String order); // — сортировка по цене (asc / desc) с использованием Stream API
    List<Model> filterByDiscount(double value); // — фильтрация по скидке (< 50 или >= 50) с использованием

}
