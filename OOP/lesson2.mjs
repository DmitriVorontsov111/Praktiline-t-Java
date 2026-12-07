class Car {
    constructor(model, fuel = 30) {
        this.model = model;
        this.fuel = fuel;
    }
    refuel() {
        this.fuel = 10;
    }
    status() {
        return `Model: ${this.model}, Fuel: ${this.fuel}`;
    }
}

const car1 = new Car("Corolla");
const car2 = new Car("Civic", 20);
car1.refuel();
car2.refuel();
car1.refuel();
console.log(car1.status());
console.log(car2.status());
console.log(car1.fuel === car2.fuel); //true

const fleet = [new Car("Toyota"), new Car("Octavia"), new Car("Focus")];

fleet[1].refuel();
fleet.forEach(car => console.log(car.status()));

