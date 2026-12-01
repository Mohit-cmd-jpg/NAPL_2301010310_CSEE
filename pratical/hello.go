package main

import "fmt"

type Book struct {
	Title   string
	Price  float64
	Copies int
}

func (b Book) TotalValue() float64 {
	return b.Price * float64(b.Copies)
}

func (b *Book) ApplyDiscount(percent float64) {
	b.Price = b.Price - (b.Price * percent / 100)
}

func main() {
	b1 := Book{"Go Programming", 500, 2}
	b2 := Book{"Java Basics", 400, 3}

	fmt.Println("Book 1 Total Value:", b1.TotalValue())
	fmt.Println("Book 2 Total Value:", b2.TotalValue())

	b1.ApplyDiscount(10)

	fmt.Println("New Price:", b1.Price)
	fmt.Println("New Total Value:", b1.TotalValue())
}