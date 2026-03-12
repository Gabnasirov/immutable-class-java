
void main() {

    Address address = new Address("Moscow");
    Person person = new Person("Rim", address);

    address.setCity("London");

    System.out.println("City inside Person: " + person.getAddress().getCity());

}
