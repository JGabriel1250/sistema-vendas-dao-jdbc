package model.dao;

import model.entites.Department;

import java.util.List;

public interface DepartmentDao {
    void insert(Department obj);
    void update(Department obj);
    void deleteById(Integer id);
    Department findyById(Integer id);
    List<Department> findAll();
}
