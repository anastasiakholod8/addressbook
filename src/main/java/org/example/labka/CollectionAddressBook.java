package org.example.labka;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CollectionAddressBook implements AddressBook {
    private ObservableList<Person> personList = FXCollections.observableArrayList();
    public ObservableList<Person>getPersonList(){
        return personList;
    }
    public void setPersonList(ObservableList<Person>personList){
        this.personList=personList;
    }
    void testData(){
        personList.add(new Person("Юлія","088888888"));
        personList.add(new Person("Анастасія","087654"));
        personList.add(new Person("Анна","7766435"));

    }


    @Override
    public void add(Person person) {
        personList.add(person);

    }

    @Override
    public void update(Person person) {

    }

    @Override
    public void remove(Person person) {

    }

    @Override
    public void delete(Person person) {
        personList.remove(person);

    }



}
