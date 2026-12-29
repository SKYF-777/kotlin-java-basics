package org.example.lecture10

class UnknownOperatorException(operator:String): CalcException("Unknown operator: $operator")