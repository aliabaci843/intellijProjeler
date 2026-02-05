package repositoryDemo;

public interface IEntityRepository<T extends IEntitiy> {

    void add(T entity);
    void update(T entity);
    void delete(T entity);
}
