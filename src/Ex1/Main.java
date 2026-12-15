package Ex1;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args){
        UserService service = new UserService();

        Optional<User> optionalUser = service.getUserById(2);

//        if(optionalUser.isPresent()){
//            User user=optionalUser.get();
//            System.out.println(user);
//        }

//        Consumer<User> c1=(user)->{
//            System.out.println("Name: "+user.getName() + " Id: "+user.getId());
//        };
//        c1.accept(optionalUser.get());

//        optionalUser.ifPresent(user->System.out.println("Name: "+user.getName()+ " Id: "+user.getId()));

//        User user=optionalUser.orElse(new User(-1,"Default user"));
//        System.out.println("Name: "+user.getName()+ " Id: "+user.getId());

//        Supplier<User> s1=()->new User(-1,"Default user");
//        System.out.println(s1.get());

//        User user=optionalUser.orElseGet(()->new User(-1,"Default user"));
//        System.out.println("Name: "+user.getName()+ " Id: "+user.getId());

//        User user=optionalUser.orElseThrow(()->new RuntimeException("User not found"));
//        System.out.println("Name: "+user.getName()+ " Id: "+user.getId());

            User user=null;
            Optional.ofNullable(user);
    }
}
