import com.doaatawfik.StudentRepo;
import com.doaatawfik.StudentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

void main() {

    // 1) Register Beans using Component Scanning
    ApplicationContext annotationCTX = new AnnotationConfigApplicationContext("com.doaatawfik");
    StudentService service1 = annotationCTX.getBean(StudentService.class);
    System.out.println(service1);
    StudentRepo repo1 = annotationCTX.getBean(StudentRepo.class);
    System.out.println(repo1);
    System.out.println(service1.getStudentRepo()); // this should have the same REF as repo bean itself "singleton scope"
}
