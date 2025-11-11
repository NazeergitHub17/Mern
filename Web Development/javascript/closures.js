// closures
//Base examples
function createGreeting(greeting){
    return function(name){
        console.log(`${greeting} ${name}!`);

    };
}

const sayHello = createGreeting("Hello");
 const sayHi = createGreeting("Hi");
 sayHello("Alice"); // "Hello, Alice!"
 sayHi("Bob"); // "Hi, Bob!"
 
 //
for(var i=0;i<3;i++){
    setTimeout(function(){
        console.log(i);
    },1000);
}

//Base example 2:  creating private variables that can’t be accessed directly
function returnCounter(){
    let count=0;
    return {
        increment:function(){
            count++;
            return count;
        },
        decrement:function(){
            count--;
            return count;
        },
        getCount:function(){
            return count;
        }
    };
}

const counter =new returnCounter();
console.log(counter.increment());
console.log(counter.increment());
console.log(counter.decrement());
console.log(counter.getCount());

 // Cannot access count directly
 console.log(counter.count); // undefined