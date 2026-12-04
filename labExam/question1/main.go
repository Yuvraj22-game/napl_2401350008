//Q1.  Unit I – Go: Calculator and Multiplication Table.

package main

import "fmt"

func main() {
	fmt.Println("Enter two numbers and an operator (+, -, *, /) only :")
	var num1, num2 float64
	var operator string

	fmt.Scan(&num1, &num2, &operator)

	switch operator {
	case "+":
		fmt.Printf("Result: %f\n", num1+num2)
	case "-":
		fmt.Printf("Result: %f\n", num1-num2)
	case "*":
		fmt.Printf("Result: %f\n", num1*num2)
	case "/":
		if num2 == 0 {
			fmt.Println("Cannot divide by zero")
		} else {
			fmt.Printf("Result: %f\n", num1/num2)
		}
	default:
		fmt.Println("Invalid operator")
	}

	fmt.Println("Enter the integer:")
	var n int
	fmt.Scan(&n)

	if n%2 == 0 {
		fmt.Println(n, "is even")
	} else {
		fmt.Println(n, "is odd")
	}
	for i := 1; i <= 10; i++ {
		fmt.Println(n, " * ", i, " = ", n*i)
	}
}
