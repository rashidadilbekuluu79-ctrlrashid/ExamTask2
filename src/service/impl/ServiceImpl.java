package service.impl;

import dao.DAO;
import dao.impl.DAOImpl;
import enums.Category;
import models.Model;
import service.ServiceModel;

import java.util.List;

public class ServiceImpl implements ServiceModel {
    public static final DAO dao = new DAOImpl();
    @Override
    public List<Model> addModel(Model model) {
        return dao.addModel(model);
    }

    @Override
    public List<Model> getAllModel() {
        return dao.getAllModel();
    }

    @Override
    public void deleteModelsById(int id) {
        dao.deleteModelsById(id);
    }

    @Override
    public Model searchArticle(int article) {
        return dao.searchArticle(article);
    }

    @Override
    public List<Model> categoryChoice(Category category) {
        return dao.categoryChoice(category);
    }

    @Override
    public List<Model> sortByPrice(String order) {
        return dao.sortByPrice(order);
    }

    @Override
    public List<Model> filterByDiscount(double value) {
        return dao.filterByDiscount(value);
    }
}
