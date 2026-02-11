package dao.impl;

import dao.DAO;
import datebse.Db;
import enums.Category;
import models.Model;

import java.util.Comparator;
import java.util.List;

public class DAOImpl implements DAO {
    @Override
    public List<Model> addModel(Model model) {
        Db.models.add(model);
        return Db.models;
    }

    @Override
    public List<Model> getAllModel() {
        return Db.models;
    }

    @Override
    public void deleteModelsById(int id) {
      Db.models.removeIf(model -> model.getId() ==id);
    }

    @Override
    public Model searchArticle(int article) {
        for (Model model: Db.models) {
            if (model.getArticle() == article) {
                return model;
            }
        }
        return null;
    }

    @Override
    public List<Model> categoryChoice(Category category) {
        return Db.models.stream().filter(model -> model.getCategory()
                .equals(category)).toList();
    }

    @Override
    public List<Model> sortByPrice(String order) {
        if (order.equals("asc")){
            return Db.models.stream().sorted(Comparator.comparing(Model::getPrice)).toList();
        }else if (order.equals("desc")) {
            return Db.models.stream().sorted(Comparator.comparing(Model::getPrice).reversed()).toList();
        }
        System.out.println("Ведено не правелное значения! ");
        return List.of();
    }

    @Override
    public List<Model> filterByDiscount(double value) {
        if (value < 50) {
            return Db.models.stream().filter(model -> model.getDiscount() < 50).toList();
        } else if (value >= 50) {
            return Db.models.stream().filter(model -> model.getDiscount() >= 50).toList();
        }
        return List.of();
    }
}
