class car {
    constructor(model) {
        this.model = model;
        this.fuel = 30;
    }
    refuel() {
        this.fuel = Math.min(60, this.fuel + 20);
    }
    Drive() {
        if (this.fuel <=10) {
            return false;
        }
        this.fuel -= 10;
        return true;
    }
    status() {
        return `Model: ${this.model}, Fuel: ${this.fuel}`;
    }
}

const fleet = [new car("Toyota"), new car("Octavia"), new car("Focus")];
fleet[0].refuel();
fleet[1].refuel();
fleet.forEach(car => console.log(car.status()));
console.assert(fleet[2].fuel === 30);
