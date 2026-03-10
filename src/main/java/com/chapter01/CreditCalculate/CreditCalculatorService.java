package com.chapter01.CreditCalculate;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class CreditCalculatorService {

    private Person getPerson(Long personId){
        simulateDelay(200);
        return new Person(personId, "xeulbn");
    }

    private List<Asset> getAssets(Person person){
        simulateDelay(200);
        return List.of(
                new Asset("House",300000),
                new Asset("Car",2500000)
        );
    }

    private List<Liability> getLiabilities(Person person){
        simulateDelay(200);
        return List.of(
                new Liability("Mortgage",20000),
                new Liability("Credit Card",100000)
        );
    }

    private void importantWork() {
        simulateDelay(200);
        System.out.println("Important work done");
    }


    public Credit calculateCredit(Long personId){
        var person = getPerson(personId);
        var assets = getAssets(person);
        var liabilities = getLiabilities(person);
        importantWork();
        return calculateCredits(assets, liabilities);
    }

    private Credit calculateCredits(List<Asset> assets, List<Liability> liabilities){
        simulateDelay(200);
        double totalAssets = assets.stream().mapToDouble(Asset::value).sum();
        double totalLiabilities = liabilities.stream().mapToDouble(Liability::amount).sum();

        double creditScore = (totalAssets - totalLiabilities)/1000;
        return new Credit(creditScore);
    }

    public Credit calculateCreditWithUnboundedThreads(Long personId) throws InterruptedException{
        var person = getPerson(personId);

        var assetsRef = new AtomicReference<List<Asset>>();
        var t1 = new Thread(()->{
            var assets = getAssets(person);
            assetsRef.set(assets);
        });

        var liabilitiesRef = new AtomicReference<List<Liability>>();
        Thread t2 = new Thread(()->{
            var liabilities = getLiabilities(person);
            liabilitiesRef.set(liabilities);
        });

        var t3 = new Thread(()->importantWork());

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        var credit = calculateCredits(assetsRef.get(),liabilitiesRef.get());
        t3.join();

        return credit;
    }

    private void simulateDelay(int milliSeconds) {
        try{
            Thread.sleep(milliSeconds);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
