const car = {
    model: 'Corolla',
    fuel: 30,
    refuel() {
        this.fuel += 10;
    },
    status() {
        return `Model: ${this.model}, Fuel: ${this.fuel}`;
    }
};
car.refuel();
car.refuel();
console.log(car.status());
