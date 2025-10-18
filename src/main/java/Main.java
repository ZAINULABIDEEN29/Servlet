import entity.Department;
import entity.Employee;
import jakarta.persistence.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("default");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction =entityManager.getTransaction();

        try {
            transaction.begin();

//            Employee zain = new Employee();
////            zain.setId(6);
//            zain.setFirstName("Zain");
//            zain.setLastName("khan");
//            zain.setEmail("zain2@gmail.com");
//            zain.setSalary(new BigDecimal("1000.00"));
//
//            Department hrDept = entityManager.find(Department.class, 1);
//            zain.setDept(hrDept);
//
//            entityManager.persist(zain);
//            System.out.println("ZAIN SAVED! ID: " + zain.getId());



//             code below

            TypedQuery<Employee> empByDeptQuery = entityManager.createNamedQuery("Employee.byDept", Employee.class);
            empByDeptQuery.setParameter("deptName", "HR");  // FIXED: "deptName" NOT 1!

            for (Employee employee : empByDeptQuery.getResultList()) {
                System.out.printf("ID: %d | %s %s | $%,.2f%n",
                        employee.getId(),
                        employee.getFirstName(),
                        employee.getLastName(),
                        employee.getSalary()
                );
            }


//            Native Query
//            Query countEmpById = entityManager.createNativeQuery(
//                    "SELECT COUNT(*) FROM employee e INNER JOIN department d ON e.dept_id = d.dept_id WHERE d.dept_name = :deptName"
//            );
//            countEmpById.setParameter("deptName", "HR");
//            System.out.println("There are " + countEmpById.getSingleResult() + " Java HR.");

            transaction.commit();
        } finally {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
