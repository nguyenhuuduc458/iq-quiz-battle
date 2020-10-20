package Server.DAO;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import utils.DTO.MemberDTO;

public abstract class BaseDAO<T> {

    private String tableName;
    private Class<T> clazz;
    DatabaseManager databaseManager = new DatabaseManager();

    public BaseDAO(String tableName, Class<T> clazz) {
        this.tableName = tableName;
        this.clazz = clazz;
    }

    public ConcurrentHashMap<String, T> getAll() {
        try {
            String query = "SELECT * FROM " + tableName;
            ConcurrentHashMap<String, T> map = new ConcurrentHashMap<>();
            ResultSet resultSet = null;
            try {
                resultSet = databaseManager.executeQuery(query);
            } catch (Exception e) {
                e.printStackTrace();
            }
            List<Field> fields = Arrays.asList(clazz.getDeclaredFields());
            for (Field field : fields) {
                field.setAccessible(true);
            }

            while (resultSet.next()) {
                T dto = null;
                try {
                    dto = clazz.getConstructor().newInstance();
                    for (Field field : fields) {
                        String name = field.getName();

                        try {
                            if (int.class.isAssignableFrom(field.getType())) {
                                int value = resultSet.getInt(name);
                                field.set(dto, value);
                            } else if (String.class.isAssignableFrom(field.getType())) {
                                String value = resultSet.getString(name);
                                field.set(dto, value);
                            }
                            map.put(fields.get(0).toString(), dto);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                    }
                  
                } catch (InstantiationException e) {
                    e.printStackTrace();
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (InvocationTargetException e) {
                    e.printStackTrace();
                } catch (NoSuchMethodException e) {
                    e.printStackTrace();
                }
            }
            return map;
        } catch (SQLException ex) {
            Logger.getLogger(BaseDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public static void main(String[] args) {
        BaseDAO<MemberDTO> dAO = new BaseDAO<MemberDTO>("tblmember", MemberDTO.class) {
        };
        System.out.println(dAO.getAll().toString());

    }

}
