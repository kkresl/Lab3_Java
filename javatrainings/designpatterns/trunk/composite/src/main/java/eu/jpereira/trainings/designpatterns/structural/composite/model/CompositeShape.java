/**
 * Copyright 2011 Joao Miguel Pereira
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */

// изменения
package eu.jpereira.trainings.designpatterns.structural.composite.model;

import java.util.ArrayList;
import java.util.List;


/**
 * @author Joao Pereira
 * 
 */
public abstract class CompositeShape extends Shape {

	List<Shape> shapes;

	public CompositeShape() {
		this.shapes = createShapesList();
	}

	// Составная фигура возвращает саму себя
	@Override
	public CompositeShape asComposite() {
		return this;
	}


	public boolean removeShape(Shape shape) {
		return shapes.remove(shape);
		// true, если фигура была в списке и удалена

	}

	/*
	 Двигаем саму фигуру (super.move) и затем каждого ребёнка.
	 Дети сами вызовут move у своих детей, поэтому движение
	 проходит по всему поддереву. Родитель при движении ребёнка не двигается
	 */
	@Override
	public void move(int xIncrement, int yIncrement) {
		super.move(xIncrement, yIncrement);
		for (Shape child : shapes) {
			child.move(xIncrement, yIncrement);
		}
	}

	public int getShapeCount() {
		return shapes.size();

	}


	public void addShape(Shape shape) {
		shapes.add(shape);
	}

	public List<Shape> getShapes() {
		return shapes;
	}


	//Прямые дети заданного типа (возвращаем новый список-копию)
	public List<Shape> getShapesByType(ShapeType type) {
		List<Shape> result = new ArrayList<Shape>();
		for (Shape child : shapes) {
			if (child.getType() == type) {
				result.add(child);
			}
		}
		return result;
	}



	/*
	Все листья дерева. Для ребёнка-контейнера рекурсивно собираем
	его листья, для ребёнка-листа добавляем его самого
	 */
	public List<Shape> getLeafShapes() {
		List<Shape> leafs = new ArrayList<Shape>();
		for (Shape child : shapes) {
			if (child.asComposite() != null) {
				leafs.addAll(child.asComposite().getLeafShapes());
			} else {
				leafs.add(child);
			}
		}
		return leafs;
	}

	/**
	 * Factory method for the list of children of this shape
	 * 
	 * @return
	 */
	protected List<Shape> createShapesList() {
		return new ArrayList<Shape>();
	}
}
